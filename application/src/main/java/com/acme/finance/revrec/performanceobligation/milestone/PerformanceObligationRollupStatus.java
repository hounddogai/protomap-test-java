package com.acme.finance.revrec.performanceobligation.milestone;

/** Where a performance obligation rollup is in its life cycle. */
public enum PerformanceObligationRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PerformanceObligationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
