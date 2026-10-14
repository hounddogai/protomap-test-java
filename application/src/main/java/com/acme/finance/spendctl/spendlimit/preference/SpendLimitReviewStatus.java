package com.acme.finance.spendctl.spendlimit.preference;

/** Where a spend limit review is in its life cycle. */
public enum SpendLimitReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SpendLimitReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
