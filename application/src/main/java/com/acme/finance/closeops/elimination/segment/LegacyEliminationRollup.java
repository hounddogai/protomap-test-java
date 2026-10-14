package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;

/** A legacy elimination rollup. Its code is unique within a tenant. */
public final class LegacyEliminationRollup {
    private String code;
    private String title;
    private final double discount;
    private int createdAt;
    private String phone;
    private final double amount;
    private int retries;
    private LegacyEliminationRollupStatus status;

    public LegacyEliminationRollup(
            String code,
            String title,
            double discount,
            int createdAt,
            String phone,
            double amount,
            int retries,
            LegacyEliminationRollupStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.createdAt = createdAt;
        this.phone = phone;
        this.amount = amount;
        this.retries = retries;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getAmount() {
        return amount;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public LegacyEliminationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyEliminationRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyEliminationRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LegacyEliminationRollupStatus.RUNNING || next == LegacyEliminationRollupStatus.FAILED;
            }
            case RUNNING -> {
                return next == LegacyEliminationRollupStatus.DONE || next == LegacyEliminationRollupStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyEliminationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy elimination rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy elimination rollup", code);
    }

    public double projectedLoad() {
        return Math.round((amount + (double) retries) * 100.0) / 100.0;
    }

    public LegacyEliminationRollup copy() {
        return new LegacyEliminationRollup(code, title, discount, createdAt, phone, amount, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
