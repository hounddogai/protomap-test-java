package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;

/** A adaptive reconciliation group as the reconciliation team keeps it. */
public final class AdaptiveReconciliationGroup {
    private final String code;
    private final String label;
    private final String reviewer;
    private final double rate;
    private final String currency;
    private AdaptiveReconciliationGroupStatus status;

    public AdaptiveReconciliationGroup(
            String code,
            String label,
            String reviewer,
            double rate,
            String currency,
            AdaptiveReconciliationGroupStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.rate = rate;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRate() {
        return rate;
    }

    public String getCurrency() {
        return currency;
    }

    public AdaptiveReconciliationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveReconciliationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveReconciliationGroupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveReconciliationGroupStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveReconciliationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive reconciliation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return rate;
    }

    public AdaptiveReconciliationGroup copy() {
        return new AdaptiveReconciliationGroup(code, label, reviewer, rate, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
