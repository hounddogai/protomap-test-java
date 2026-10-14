package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;

/** A default spend limit quota. Its code is unique within a tenant. */
public final class DefaultSpendLimitQuota {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final int quantity;
    private final String locale;
    private DefaultSpendLimitQuotaStatus status;

    public DefaultSpendLimitQuota(
            String code,
            String name,
            double approvalLimit,
            int quantity,
            String locale,
            DefaultSpendLimitQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLocale() {
        return locale;
    }

    public DefaultSpendLimitQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitQuotaStatus status) {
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

    public boolean canMoveTo(DefaultSpendLimitQuotaStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultSpendLimitQuotaStatus.DONE;
            }
            case QUEUED -> {
                return next == DefaultSpendLimitQuotaStatus.DONE;
            }
            case RUNNING -> {
                return next == DefaultSpendLimitQuotaStatus.DONE;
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

    public void moveTo(DefaultSpendLimitQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default spend limit quota", code);
    }

    public double projectedValue() {
        return Math.round(((double) quantity + approvalLimit) * 100.0) / 100.0;
    }

    public DefaultSpendLimitQuota copy() {
        return new DefaultSpendLimitQuota(code, name, approvalLimit, quantity, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
