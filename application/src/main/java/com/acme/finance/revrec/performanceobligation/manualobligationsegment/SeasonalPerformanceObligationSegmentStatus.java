package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** Where a seasonal performance obligation segment is in its life cycle. */
public enum SeasonalPerformanceObligationSegmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalPerformanceObligationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
