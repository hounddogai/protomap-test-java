package com.acme.finance.revrec.performanceobligation.exception;

/** Where a adaptive performance obligation claim is in its life cycle. */
public enum AdaptivePerformanceObligationClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptivePerformanceObligationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
