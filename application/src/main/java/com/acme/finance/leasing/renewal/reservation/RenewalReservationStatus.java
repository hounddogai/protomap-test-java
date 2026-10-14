package com.acme.finance.leasing.renewal.reservation;

/** Where a renewal reservation is in its life cycle. */
public enum RenewalReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RenewalReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
