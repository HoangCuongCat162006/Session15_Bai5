package org.example.session15_bai5.controller;

import com.example.demo.exception.VoucherException;
import com.example.demo.model.AppUser;
import com.example.demo.model.UserVoucher;
import com.example.demo.model.Voucher;
import com.example.demo.repository.AppUserRepository;
import com.example.demo.repository.UserVoucherRepository;
import com.example.demo.repository.VoucherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {

    private final VoucherRepository voucherRepository;
    private final AppUserRepository appUserRepository;
    private final UserVoucherRepository userVoucherRepository;

    public VoucherService(
            VoucherRepository voucherRepository,
            AppUserRepository appUserRepository,
            UserVoucherRepository userVoucherRepository
    ) {
        this.voucherRepository = voucherRepository;
        this.appUserRepository = appUserRepository;
        this.userVoucherRepository = userVoucherRepository;
    }

    @Transactional
    public String applyVoucher(Long userId, String voucherCode) {

        if (userId == null || userId <= 0) {
            throw new VoucherException("Người dùng không hợp lệ");
        }

        if (voucherCode == null || voucherCode.trim().isEmpty()) {
            throw new VoucherException("Mã giảm giá không được để trống");
        }

        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new VoucherException("Không tìm thấy người dùng"));

        /*
            Quan trọng:
            Hàm này dùng PESSIMISTIC_WRITE.
            Khi một request đọc voucher, dòng voucher trong DB sẽ bị khóa để tránh race condition.
        */
        Voucher voucher = voucherRepository.findByCodeForUpdate(voucherCode.trim())
                .orElseThrow(() -> new VoucherException("Mã giảm giá không tồn tại"));

        if (!"ACTIVE".equalsIgnoreCase(voucher.getStatus())) {
            throw new VoucherException("Mã giảm giá đã bị vô hiệu hóa");
        }

        if (voucher.getExpiredAt() != null && voucher.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new VoucherException("Mã giảm giá đã hết hạn sử dụng");
        }

        boolean alreadyUsed = userVoucherRepository.existsByUserIdAndVoucherId(user.getId(), voucher.getId());

        if (alreadyUsed) {
            throw new VoucherException("Bạn đã sử dụng mã giảm giá này rồi");
        }

        if (voucher.getUsedQuantity() >= voucher.getTotalQuantity()) {
            throw new VoucherException("Mã giảm giá đã hết lượt sử dụng");
        }

        voucher.setUsedQuantity(voucher.getUsedQuantity() + 1);
        voucherRepository.save(voucher);

        UserVoucher userVoucher = new UserVoucher(user, voucher, LocalDateTime.now());
        userVoucherRepository.save(userVoucher);

        return "Áp dụng mã giảm giá thành công";
    }
}