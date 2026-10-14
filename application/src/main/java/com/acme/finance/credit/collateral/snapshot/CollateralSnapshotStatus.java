package com.acme.finance.credit.collateral.snapshot;

/** Where a collateral snapshot is in its life cycle. */
public enum CollateralSnapshotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CollateralSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
