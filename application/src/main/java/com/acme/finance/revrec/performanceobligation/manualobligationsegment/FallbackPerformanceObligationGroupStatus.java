package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** Where a fallback performance obligation group is in its life cycle. */
public enum FallbackPerformanceObligationGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackPerformanceObligationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
