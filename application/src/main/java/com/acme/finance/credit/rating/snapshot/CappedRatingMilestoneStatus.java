package com.acme.finance.credit.rating.snapshot;

/** Where a capped rating milestone is in its life cycle. */
public enum CappedRatingMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedRatingMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
