package com.acme.finance.leasing.renewal.review;

/** Where a pending renewal checkpoint is in its life cycle. */
public enum PendingRenewalCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingRenewalCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
