package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;

/** A legacy accrual notice as the accrual team keeps it. */
public final class LegacyAccrualNotice {
    private final String code;
    private final String name;
    private final int priority;
    private final String locale;
    private final double taxRate;
    private final double floorValue;
    private final double approvalLimit;
    private final boolean active;
    private LegacyAccrualNoticeStatus status;

    public LegacyAccrualNotice(
            String code,
            String name,
            int priority,
            String locale,
            double taxRate,
            double floorValue,
            double approvalLimit,
            boolean active,
            LegacyAccrualNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.locale = locale;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isActive() {
        return active;
    }

    public LegacyAccrualNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAccrualNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAccrualNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LegacyAccrualNoticeStatus.ACTIVE || next == LegacyAccrualNoticeStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LegacyAccrualNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAccrualNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy accrual notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round((taxRate + floorValue) * 100.0) / 100.0;
    }

    public LegacyAccrualNotice copy() {
        return new LegacyAccrualNotice(
                code,
                name,
                priority,
                locale,
                taxRate,
                floorValue,
                approvalLimit,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
