package com.acme.finance.revrec.billing.rule;

/** Where a billing rollup is in its life cycle. */
public enum BillingRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BillingRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
