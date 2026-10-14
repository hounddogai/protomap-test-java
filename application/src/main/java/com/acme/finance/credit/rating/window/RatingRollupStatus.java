package com.acme.finance.credit.rating.window;

/** Where a rating rollup is in its life cycle. */
public enum RatingRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RatingRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
