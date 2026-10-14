package com.acme.finance.closeops.accrual.policy;

/** Where a accrual snapshot is in its life cycle. */
public enum AccrualSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
