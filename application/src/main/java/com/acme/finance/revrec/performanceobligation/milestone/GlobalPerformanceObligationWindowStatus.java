package com.acme.finance.revrec.performanceobligation.milestone;

/** Where a global performance obligation window is in its life cycle. */
public enum GlobalPerformanceObligationWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalPerformanceObligationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
