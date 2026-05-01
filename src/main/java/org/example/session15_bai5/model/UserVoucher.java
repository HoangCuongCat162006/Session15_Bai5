package org.example.session15_bai5.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_vouchers",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "voucher_id"})
        }
)
public class UserVoucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime usedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

    @ManyToOne
    @JoinColumn(name = "voucher_id")
    private Voucher voucher;

    public UserVoucher() {
    }

    public UserVoucher(AppUser user, Voucher voucher, LocalDateTime usedAt) {
        this.user = user;
        this.voucher = voucher;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public AppUser getUser() {
        return user;
    }

    public Voucher getVoucher() {
        return voucher;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public void setVoucher(Voucher voucher) {
        this.voucher = voucher;
    }
}