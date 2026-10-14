package com.acme.finance.cashmgmt.cashposition.reservation;

/** Where a adaptive cash position request is in its life cycle. */
public enum AdaptiveCashPositionRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveCashPositionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
