package com.acme.finance.investor.fund.summary;

/** Where a fund reservation is in its life cycle. */
public enum FundReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FundReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
