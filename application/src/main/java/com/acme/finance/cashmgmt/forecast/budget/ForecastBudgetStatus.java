package com.acme.finance.cashmgmt.forecast.budget;

/** Where a forecast budget is in its life cycle. */
public enum ForecastBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
