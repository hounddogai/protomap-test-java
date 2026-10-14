package com.acme.finance.revrec.performanceobligation.claim;

/** Where a tiered performance obligation review is in its life cycle. */
public enum TieredPerformanceObligationReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredPerformanceObligationReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
