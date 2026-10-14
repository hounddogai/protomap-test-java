package com.acme.finance.closeops.reconciliation.estimate;

/** Where a reconciliation estimate is in its life cycle. */
public enum ReconciliationEstimateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ReconciliationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
