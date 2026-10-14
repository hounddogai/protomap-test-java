package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;

/** One credit line audit, with what the planners need to act on it. */
public final class CreditLineAudit {
    private String code;
    private final String label;
    private final boolean pinned;
    private double amount;
    private double ceiling;
    private CreditLineAuditStatus status;

    public CreditLineAudit(
            String code,
            String label,
            boolean pinned,
            double amount,
            double ceiling,
            CreditLineAuditStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.amount = amount;
        this.ceiling = ceiling;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public CreditLineAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineAuditStatus status) {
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

    public boolean canMoveTo(CreditLineAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CreditLineAuditStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CreditLineAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line audit", code);
    }

    public double effectiveValue() {
        return Math.round(ceiling * amount * 100.0) / 100.0;
    }

    public CreditLineAudit copy() {
        return new CreditLineAudit(code, label, pinned, amount, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
