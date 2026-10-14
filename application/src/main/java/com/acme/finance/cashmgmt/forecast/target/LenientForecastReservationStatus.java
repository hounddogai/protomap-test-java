package com.acme.finance.cashmgmt.forecast.target;

/** Where a lenient forecast reservation is in its life cycle. */
public enum LenientForecastReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientForecastReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
