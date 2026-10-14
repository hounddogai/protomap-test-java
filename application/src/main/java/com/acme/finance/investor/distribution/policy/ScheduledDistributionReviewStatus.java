package com.acme.finance.investor.distribution.policy;

/** Where a scheduled distribution review is in its life cycle. */
public enum ScheduledDistributionReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledDistributionReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
