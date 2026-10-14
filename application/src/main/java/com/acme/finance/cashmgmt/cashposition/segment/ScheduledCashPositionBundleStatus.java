package com.acme.finance.cashmgmt.cashposition.segment;

/** Where a scheduled cash position bundle is in its life cycle. */
public enum ScheduledCashPositionBundleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledCashPositionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
