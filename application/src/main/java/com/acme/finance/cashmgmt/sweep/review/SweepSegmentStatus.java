package com.acme.finance.cashmgmt.sweep.review;

/** Where a sweep segment is in its life cycle. */
public enum SweepSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
