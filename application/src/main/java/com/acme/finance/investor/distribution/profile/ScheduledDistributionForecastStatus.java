package com.acme.finance.investor.distribution.profile;

/** Where a scheduled distribution forecast is in its life cycle. */
public enum ScheduledDistributionForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledDistributionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
