package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** Where a tiered sweep review is in its life cycle. */
public enum TieredSweepReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredSweepReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
