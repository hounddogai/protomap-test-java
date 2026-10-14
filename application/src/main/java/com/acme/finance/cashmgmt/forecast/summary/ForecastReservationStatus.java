package com.acme.finance.cashmgmt.forecast.summary;

/** Where a forecast reservation is in its life cycle. */
public enum ForecastReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ForecastReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
