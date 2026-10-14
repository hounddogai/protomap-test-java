package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** Where a sweep reservation is in its life cycle. */
public enum SweepReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SweepReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
