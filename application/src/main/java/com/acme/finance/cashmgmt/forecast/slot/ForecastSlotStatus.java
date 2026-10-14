package com.acme.finance.cashmgmt.forecast.slot;

/** Where a forecast slot is in its life cycle. */
public enum ForecastSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
