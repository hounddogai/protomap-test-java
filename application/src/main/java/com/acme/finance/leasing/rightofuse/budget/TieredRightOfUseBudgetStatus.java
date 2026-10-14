package com.acme.finance.leasing.rightofuse.budget;

/** Where a tiered right of use budget is in its life cycle. */
public enum TieredRightOfUseBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredRightOfUseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
