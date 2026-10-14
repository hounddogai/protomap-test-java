package com.acme.finance.investor.capitalcall.request;

/** Where a seasonal capital call reservation is in its life cycle. */
public enum SeasonalCapitalCallReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalCapitalCallReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
