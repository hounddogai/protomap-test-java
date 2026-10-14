package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** Where a tiered performance obligation segment is in its life cycle. */
public enum TieredPerformanceObligationSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredPerformanceObligationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
