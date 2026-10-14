package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** Where a default forecast tier is in its life cycle. */
public enum DefaultForecastTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultForecastTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
