package com.acme.finance.credit.rating.cycle;

/** Where a adaptive rating cycle is in its life cycle. */
public enum AdaptiveRatingCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveRatingCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
