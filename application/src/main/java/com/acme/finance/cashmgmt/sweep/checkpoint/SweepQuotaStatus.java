package com.acme.finance.cashmgmt.sweep.checkpoint;

/** Where a sweep quota is in its life cycle. */
public enum SweepQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
