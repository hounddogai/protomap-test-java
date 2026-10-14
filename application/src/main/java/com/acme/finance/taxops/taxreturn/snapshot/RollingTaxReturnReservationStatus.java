package com.acme.finance.taxops.taxreturn.snapshot;

/** Where a rolling tax return reservation is in its life cycle. */
public enum RollingTaxReturnReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingTaxReturnReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
