package com.acme.finance.investor.capitalcall.cycle;

/** Where a capital call reservation is in its life cycle. */
public enum CapitalCallReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CapitalCallReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
