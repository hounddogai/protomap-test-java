package com.acme.finance.credit.creditline.milestone;

/** Where a credit line rule is in its life cycle. */
public enum CreditLineRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CreditLineRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
