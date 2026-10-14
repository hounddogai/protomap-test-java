package com.acme.finance.closeops.journal.reservation;

/** Where a journal reservation is in its life cycle. */
public enum JournalReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    JournalReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
