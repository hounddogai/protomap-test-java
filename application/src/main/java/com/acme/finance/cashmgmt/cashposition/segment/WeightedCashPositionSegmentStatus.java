package com.acme.finance.cashmgmt.cashposition.segment;

/** Where a weighted cash position segment is in its life cycle. */
public enum WeightedCashPositionSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedCashPositionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
