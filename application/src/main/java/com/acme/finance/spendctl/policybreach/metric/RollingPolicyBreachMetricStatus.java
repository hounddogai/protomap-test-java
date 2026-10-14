package com.acme.finance.spendctl.policybreach.metric;

/** Where a rolling policy breach metric is in its life cycle. */
public enum RollingPolicyBreachMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingPolicyBreachMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
