package com.acme.finance.cashmgmt.forecast.manifest;

/** Where a tiered forecast metric is in its life cycle. */
public enum TieredForecastMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredForecastMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
