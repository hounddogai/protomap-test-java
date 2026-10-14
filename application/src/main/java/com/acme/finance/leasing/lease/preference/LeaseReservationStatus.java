package com.acme.finance.leasing.lease.preference;

/** Where a lease reservation is in its life cycle. */
public enum LeaseReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LeaseReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
