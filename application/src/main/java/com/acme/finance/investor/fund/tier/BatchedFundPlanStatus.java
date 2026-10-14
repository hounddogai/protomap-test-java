package com.acme.finance.investor.fund.tier;

/** Where a batched fund plan is in its life cycle. */
public enum BatchedFundPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedFundPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
