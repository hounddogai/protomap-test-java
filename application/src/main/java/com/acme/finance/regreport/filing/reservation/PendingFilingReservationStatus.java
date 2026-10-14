package com.acme.finance.regreport.filing.reservation;

/** Where a pending filing reservation is in its life cycle. */
public enum PendingFilingReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingFilingReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
