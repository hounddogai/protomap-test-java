package com.acme.finance.cashmgmt.forecast.threshold;

/** Where a forecast threshold is in its life cycle. */
public enum ForecastThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
