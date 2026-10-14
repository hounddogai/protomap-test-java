package com.acme.finance.closeops.consolidation.reservation;

/** Where a primary consolidation reservation is in its life cycle. */
public enum PrimaryConsolidationReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryConsolidationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
