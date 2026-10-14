package com.acme.finance.cashmgmt.forecast.segment;

/** Where a forecast estimate is in its life cycle. */
public enum ForecastEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
