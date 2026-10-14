package com.acme.finance.cashmgmt.forecast.manifest;

/** Where a rolling forecast draft is in its life cycle. */
public enum RollingForecastDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingForecastDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
