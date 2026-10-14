package com.acme.finance.cashmgmt.forecast.reservation;

/** Where a global forecast reservation is in its life cycle. */
public enum GlobalForecastReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalForecastReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
