package com.acme.finance.closeops.accrual.summary;

/** Where a accrual reservation is in its life cycle. */
public enum AccrualReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
