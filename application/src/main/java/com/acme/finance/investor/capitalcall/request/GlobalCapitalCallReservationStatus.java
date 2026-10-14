package com.acme.finance.investor.capitalcall.request;

/** Where a global capital call reservation is in its life cycle. */
public enum GlobalCapitalCallReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalCapitalCallReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
