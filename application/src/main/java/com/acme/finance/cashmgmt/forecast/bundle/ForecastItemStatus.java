package com.acme.finance.cashmgmt.forecast.bundle;

/** Where a forecast item is in its life cycle. */
public enum ForecastItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
