package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.text.Text;

/** One billing bundle, with what the planners need to act on it. */
public final class BillingBundle {
    private final String code;
    private final String label;
    private final double minimum;
    private final String ownerId;
    private final double interestRate;
    private BillingBundleStatus status;

    public BillingBundle(
            String code,
            String label,
            double minimum,
            String ownerId,
            double interestRate,
            BillingBundleStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.ownerId = ownerId;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BillingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BillingBundleStatus status) {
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

    public boolean canMoveTo(BillingBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BillingBundleStatus.PENDING;
            }
            case PENDING -> {
                return next == BillingBundleStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == BillingBundleStatus.SUSPENDED || next == BillingBundleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round((minimum - interestRate) * 100.0) / 100.0;
    }

    public BillingBundle copy() {
        return new BillingBundle(code, label, minimum, ownerId, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
