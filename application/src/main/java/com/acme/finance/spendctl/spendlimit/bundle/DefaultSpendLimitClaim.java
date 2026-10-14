package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;

/** A default spend limit claim. Its code is unique within a tenant. */
public final class DefaultSpendLimitClaim {
    private final String code;
    private final String label;
    private final double threshold;
    private final String timezone;
    private final int attempts;
    private final String invoiceRef;
    private final int capacity;
    private DefaultSpendLimitClaimStatus status;

    public DefaultSpendLimitClaim(
            String code,
            String label,
            double threshold,
            String timezone,
            int attempts,
            String invoiceRef,
            int capacity,
            DefaultSpendLimitClaimStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.timezone = timezone;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public DefaultSpendLimitClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultSpendLimitClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultSpendLimitClaimStatus.SCHEDULED || next == DefaultSpendLimitClaimStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == DefaultSpendLimitClaimStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DefaultSpendLimitClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultSpendLimitClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default spend limit claim", code);
    }

    public double projectedTotal() {
        return Math.round(((double) attempts + threshold) * 100.0) / 100.0;
    }

    public DefaultSpendLimitClaim copy() {
        return new DefaultSpendLimitClaim(code, label, threshold, timezone, attempts, invoiceRef, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
