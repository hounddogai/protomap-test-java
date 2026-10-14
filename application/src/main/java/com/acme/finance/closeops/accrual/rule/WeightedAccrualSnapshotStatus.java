package com.acme.finance.closeops.accrual.rule;

/** Where a weighted accrual snapshot is in its life cycle. */
public enum WeightedAccrualSnapshotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedAccrualSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
