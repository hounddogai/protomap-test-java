package com.acme.finance.cashmgmt.cashposition.target;

/** Where a lenient cash position target is in its life cycle. */
public enum LenientCashPositionTargetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientCashPositionTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
