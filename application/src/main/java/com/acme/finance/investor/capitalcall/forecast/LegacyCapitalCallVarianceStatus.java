package com.acme.finance.investor.capitalcall.forecast;

/** Where a legacy capital call variance is in its life cycle. */
public enum LegacyCapitalCallVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyCapitalCallVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
