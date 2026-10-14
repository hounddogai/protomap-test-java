package com.acme.finance.cashmgmt.cashposition.reservation;

/** Where a strict cash position reservation is in its life cycle. */
public enum StrictCashPositionReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictCashPositionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
