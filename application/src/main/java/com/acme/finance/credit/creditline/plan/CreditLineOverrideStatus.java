package com.acme.finance.credit.creditline.plan;

/** Where a credit line override is in its life cycle. */
public enum CreditLineOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CreditLineOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
