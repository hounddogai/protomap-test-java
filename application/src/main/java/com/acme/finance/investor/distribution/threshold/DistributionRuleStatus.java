package com.acme.finance.investor.distribution.threshold;

/** Where a distribution rule is in its life cycle. */
public enum DistributionRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
