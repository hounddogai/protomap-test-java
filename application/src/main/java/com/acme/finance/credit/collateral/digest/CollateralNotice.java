package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;

/** A collateral notice as the collateral team keeps it. */
public final class CollateralNotice {
    private String code;
    private String label;
    private final double amount;
    private final String timezone;
    private int priority;
    private CollateralNoticeStatus status;

    public CollateralNotice(
            String code,
            String label,
            double amount,
            String timezone,
            int priority,
            CollateralNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.timezone = timezone;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public CollateralNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CollateralNoticeStatus.IN_REVIEW || next == CollateralNoticeStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == CollateralNoticeStatus.RESOLVED || next == CollateralNoticeStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) priority * amount * 100.0) / 100.0;
    }

    public CollateralNotice copy() {
        return new CollateralNotice(code, label, amount, timezone, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
