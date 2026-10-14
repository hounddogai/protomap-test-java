package com.acme.finance.revrec.performanceobligation.claim;

/** Where a performance obligation claim is in its life cycle. */
public enum PerformanceObligationClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PerformanceObligationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
