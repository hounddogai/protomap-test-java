package com.acme.finance.credit.exposure.reservation;

/** Where a fallback exposure budget is in its life cycle. */
public enum FallbackExposureBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackExposureBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
