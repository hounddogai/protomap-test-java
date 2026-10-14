package com.acme.finance.credit.limitbreach.digest;

/** Where a primary limit breach segment is in its life cycle. */
public enum PrimaryLimitBreachSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryLimitBreachSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
