package com.acme.finance.credit.exposure.segment;

/** Where a default exposure budget is in its life cycle. */
public enum DefaultExposureBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultExposureBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
