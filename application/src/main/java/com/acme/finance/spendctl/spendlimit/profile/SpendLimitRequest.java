package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;

/** A spend limit request. Its code is unique within a tenant. */
public final class SpendLimitRequest {
    private String code;
    private String title;
    private final double discount;
    private int expiresAt;
    private String phone;
    private SpendLimitRequestStatus status;

    public SpendLimitRequest(
            String code,
            String title,
            double discount,
            int expiresAt,
            String phone,
            SpendLimitRequestStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public SpendLimitRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SpendLimitRequestStatus.APPROVED || next == SpendLimitRequestStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SpendLimitRequestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round((double) expiresAt * discount * 100.0) / 100.0;
    }

    public SpendLimitRequest copy() {
        return new SpendLimitRequest(code, title, discount, expiresAt, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
