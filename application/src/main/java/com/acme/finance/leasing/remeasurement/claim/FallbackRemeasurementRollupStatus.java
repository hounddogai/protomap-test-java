package com.acme.finance.leasing.remeasurement.claim;

/** Where a fallback remeasurement rollup is in its life cycle. */
public enum FallbackRemeasurementRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackRemeasurementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
