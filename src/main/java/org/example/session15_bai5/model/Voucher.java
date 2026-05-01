package org.example.session15_bai5.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vouchers")
public class Voucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    private Integer totalQuantity;

    private Integer usedQuantity;

    private String status;

    private LocalDateTime expiredAt;

    @OneToMany(mappedBy = "voucher")
    private List<UserVoucher> userVouchers = new ArrayList<>();

    public Voucher() {
    }

    public Voucher(String code, Integer totalQuantity, Integer usedQuantity, String status, LocalDateTime expiredAt) {
        this.code = code;
        this.totalQuantity = totalQuantity;
        this.usedQuantity = usedQuantity;
        this.status = status;
        this.expiredAt = expiredAt;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public Integer getTotalQuantity() {
        return totalQuantity;
    }

    public Integer getUsedQuantity() {
        return usedQuantity;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public List<UserVoucher> getUserVouchers() {
        return userVouchers;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTotalQuantity(Integer totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public void setUsedQuantity(Integer usedQuantity) {
        this.usedQuantity = usedQuantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }

    public void setUserVouchers(List<UserVoucher> userVouchers) {
        this.userVouchers = userVouchers;
    }
}