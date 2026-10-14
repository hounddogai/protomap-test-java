package com.acme.finance.closeops.consolidation.reservation;

/** Where a scheduled consolidation reservation is in its life cycle. */
public enum ScheduledConsolidationReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledConsolidationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
