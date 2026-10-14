package com.acme.finance.revrec.performanceobligation.ledger;

/** Where a performance obligation adjustment is in its life cycle. */
public enum PerformanceObligationAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
