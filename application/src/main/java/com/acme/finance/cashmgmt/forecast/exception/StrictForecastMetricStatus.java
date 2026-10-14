package com.acme.finance.cashmgmt.forecast.exception;

/** Where a strict forecast metric is in its life cycle. */
public enum StrictForecastMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictForecastMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
