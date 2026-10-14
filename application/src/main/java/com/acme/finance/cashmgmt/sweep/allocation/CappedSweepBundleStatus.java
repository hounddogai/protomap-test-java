package com.acme.finance.cashmgmt.sweep.allocation;

/** Where a capped sweep bundle is in its life cycle. */
public enum CappedSweepBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedSweepBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
