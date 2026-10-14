package com.acme.finance.regreport.statutoryreturn.request;

/** Where a legacy statutory return reservation is in its life cycle. */
public enum LegacyStatutoryReturnReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyStatutoryReturnReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
