package com.acme.finance.spendctl.policybreach.breachmetric;

/** Where a weighted policy breach metric is in its life cycle. */
public enum WeightedPolicyBreachMetricStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedPolicyBreachMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
