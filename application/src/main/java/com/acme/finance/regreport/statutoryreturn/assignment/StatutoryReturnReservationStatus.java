package com.acme.finance.regreport.statutoryreturn.assignment;

/** Where a statutory return reservation is in its life cycle. */
public enum StatutoryReturnReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
