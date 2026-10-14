package com.acme.finance.cashmgmt.forecast.audit;

/** Where a adaptive forecast adjustment is in its life cycle. */
public enum AdaptiveForecastAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveForecastAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
