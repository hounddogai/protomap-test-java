package com.acme.finance.investor.nav.slot;

/** Where a adaptive nav review is in its life cycle. */
public enum AdaptiveNavReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveNavReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
