package com.acme.finance.revrec.performanceobligation.claim;

/** Where a performance obligation plan is in its life cycle. */
public enum PerformanceObligationPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
