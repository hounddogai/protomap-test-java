package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** Where a performance obligation assignment is in its life cycle. */
public enum PerformanceObligationAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
