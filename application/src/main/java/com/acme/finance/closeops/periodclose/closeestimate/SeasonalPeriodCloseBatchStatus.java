package com.acme.finance.closeops.periodclose.closeestimate;

/** Where a seasonal period close batch is in its life cycle. */
public enum SeasonalPeriodCloseBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalPeriodCloseBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
