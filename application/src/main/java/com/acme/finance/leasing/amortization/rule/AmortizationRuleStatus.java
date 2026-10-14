package com.acme.finance.leasing.amortization.rule;

/** Where a amortization rule is in its life cycle. */
public enum AmortizationRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AmortizationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
