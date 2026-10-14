package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** Where a cash position window is in its life cycle. */
public enum CashPositionWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CashPositionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
