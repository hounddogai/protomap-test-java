package com.acme.finance.cashmgmt.forecast.forecastreservation;

/** Where a regional forecast reservation is in its life cycle. */
public enum RegionalForecastReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalForecastReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
