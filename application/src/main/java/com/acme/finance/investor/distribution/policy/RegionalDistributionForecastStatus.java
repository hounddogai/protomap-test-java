package com.acme.finance.investor.distribution.policy;

/** Where a regional distribution forecast is in its life cycle. */
public enum RegionalDistributionForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalDistributionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
