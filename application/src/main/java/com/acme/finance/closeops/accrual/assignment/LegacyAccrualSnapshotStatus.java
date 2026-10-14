package com.acme.finance.closeops.accrual.assignment;

/** Where a legacy accrual snapshot is in its life cycle. */
public enum LegacyAccrualSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyAccrualSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
