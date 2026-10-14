package com.acme.finance.cashmgmt.sweep.segment;

/** Where a lenient sweep override is in its life cycle. */
public enum LenientSweepOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientSweepOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
