package com.acme.finance.revrec.billing.budget;

/** Where a regional billing estimate is in its life cycle. */
public enum RegionalBillingEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalBillingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
