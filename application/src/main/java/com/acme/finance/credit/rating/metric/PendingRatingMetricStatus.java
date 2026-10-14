package com.acme.finance.credit.rating.metric;

/** Where a pending rating metric is in its life cycle. */
public enum PendingRatingMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingRatingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
