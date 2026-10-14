package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** Where a batched sweep notice is in its life cycle. */
public enum BatchedSweepNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedSweepNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
