package com.acme.finance.cashmgmt.forecast.reservation;

/** Where a forecast target is in its life cycle. */
public enum ForecastTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ForecastTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
