package com.acme.finance.closeops.periodclose.recorditem;

/** Where a rolling period close snapshot is in its life cycle. */
public enum RollingPeriodCloseSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingPeriodCloseSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
