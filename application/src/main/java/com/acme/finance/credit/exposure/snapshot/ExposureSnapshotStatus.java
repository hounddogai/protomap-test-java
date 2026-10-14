package com.acme.finance.credit.exposure.snapshot;

/** Where a exposure snapshot is in its life cycle. */
public enum ExposureSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ExposureSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
