package com.acme.finance.taxops.filing.threshold;

/** Where a filing rule is in its life cycle. */
public enum FilingRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FilingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
