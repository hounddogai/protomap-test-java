package com.acme.finance.revrec.performanceobligation.segment;

/** Where a performance obligation tier is in its life cycle. */
public enum PerformanceObligationTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PerformanceObligationTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
