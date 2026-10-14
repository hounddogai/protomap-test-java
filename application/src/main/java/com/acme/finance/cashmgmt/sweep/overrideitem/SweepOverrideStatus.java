package com.acme.finance.cashmgmt.sweep.overrideitem;

/** Where a sweep override is in its life cycle. */
public enum SweepOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
