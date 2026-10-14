package com.acme.finance.investor.capitalcall.estimate;

/** Where a regional capital call estimate is in its life cycle. */
public enum RegionalCapitalCallEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalCapitalCallEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
