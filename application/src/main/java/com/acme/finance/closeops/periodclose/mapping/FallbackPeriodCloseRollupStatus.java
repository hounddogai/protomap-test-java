package com.acme.finance.closeops.periodclose.mapping;

/** Where a fallback period close rollup is in its life cycle. */
public enum FallbackPeriodCloseRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackPeriodCloseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
