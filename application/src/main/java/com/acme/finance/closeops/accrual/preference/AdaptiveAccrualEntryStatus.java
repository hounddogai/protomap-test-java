package com.acme.finance.closeops.accrual.preference;

/** Where a adaptive accrual entry is in its life cycle. */
public enum AdaptiveAccrualEntryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveAccrualEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
