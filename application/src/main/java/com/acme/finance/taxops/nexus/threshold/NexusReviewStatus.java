package com.acme.finance.taxops.nexus.threshold;

/** Where a nexus review is in its life cycle. */
public enum NexusReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NexusReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
