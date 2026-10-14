package com.acme.finance.credit.rating.request;

/** Where a batched rating adjustment is in its life cycle. */
public enum BatchedRatingAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedRatingAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
