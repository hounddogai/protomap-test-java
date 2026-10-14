package com.acme.finance.credit.exposure.allocation;

/** Where a exposure budget is in its life cycle. */
public enum ExposureBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ExposureBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
