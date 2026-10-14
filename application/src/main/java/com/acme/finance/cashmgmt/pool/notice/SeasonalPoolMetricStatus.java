package com.acme.finance.cashmgmt.pool.notice;

/** Where a seasonal pool metric is in its life cycle. */
public enum SeasonalPoolMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalPoolMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
