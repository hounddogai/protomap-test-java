package com.acme.finance.investor.distribution.variance;

/** Where a distribution forecast is in its life cycle. */
public enum DistributionForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DistributionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
