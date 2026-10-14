package com.acme.finance.revrec.deferral.reservation;

/** Where a deferral reservation is in its life cycle. */
public enum DeferralReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DeferralReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
