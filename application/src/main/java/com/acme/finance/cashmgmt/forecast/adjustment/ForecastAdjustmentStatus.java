package com.acme.finance.cashmgmt.forecast.adjustment;

/** Where a forecast adjustment is in its life cycle. */
public enum ForecastAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
