package com.acme.finance.credit.rating.rule;

/** Where a rating bundle is in its life cycle. */
public enum RatingBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RatingBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
