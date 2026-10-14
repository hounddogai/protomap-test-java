package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** Where a adaptive performance obligation policy is in its life cycle. */
public enum AdaptivePerformanceObligationPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptivePerformanceObligationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
