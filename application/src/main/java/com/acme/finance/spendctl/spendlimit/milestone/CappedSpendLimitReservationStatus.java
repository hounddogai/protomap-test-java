package com.acme.finance.spendctl.spendlimit.milestone;

/** Where a capped spend limit reservation is in its life cycle. */
public enum CappedSpendLimitReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedSpendLimitReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
