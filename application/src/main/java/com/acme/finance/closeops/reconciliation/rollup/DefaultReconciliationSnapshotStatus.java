package com.acme.finance.closeops.reconciliation.rollup;

/** Where a default reconciliation snapshot is in its life cycle. */
public enum DefaultReconciliationSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultReconciliationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
