package com.acme.finance.taxops.taxreturn.returnpolicy;

/** Where a weighted tax return forecast is in its life cycle. */
public enum WeightedTaxReturnForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedTaxReturnForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
