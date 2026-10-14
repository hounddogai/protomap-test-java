package com.acme.finance.investor.capitalcall.estimate;

/** Where a capital call variance is in its life cycle. */
public enum CapitalCallVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CapitalCallVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
