package com.acme.finance.cashmgmt.sweep.rollup;

/** Where a sweep rollup is in its life cycle. */
public enum SweepRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
