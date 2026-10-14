package com.acme.finance.cashmgmt.pool.poolbudget;

/** Where a primary pool budget is in its life cycle. */
public enum PrimaryPoolBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryPoolBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
