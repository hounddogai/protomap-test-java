package com.acme.finance.cashmgmt.forecast.reservation;

/** Where a weighted forecast reservation is in its life cycle. */
public enum WeightedForecastReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedForecastReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
