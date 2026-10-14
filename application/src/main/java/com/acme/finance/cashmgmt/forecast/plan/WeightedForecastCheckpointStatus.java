package com.acme.finance.cashmgmt.forecast.plan;

/** Where a weighted forecast checkpoint is in its life cycle. */
public enum WeightedForecastCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedForecastCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
