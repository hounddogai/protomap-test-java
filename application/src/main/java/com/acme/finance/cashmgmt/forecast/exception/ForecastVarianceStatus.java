package com.acme.finance.cashmgmt.forecast.exception;

/** Where a forecast variance is in its life cycle. */
public enum ForecastVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
