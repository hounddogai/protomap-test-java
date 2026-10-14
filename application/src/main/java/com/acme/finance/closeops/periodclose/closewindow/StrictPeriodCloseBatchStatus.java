package com.acme.finance.closeops.periodclose.closewindow;

/** Where a strict period close batch is in its life cycle. */
public enum StrictPeriodCloseBatchStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictPeriodCloseBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
