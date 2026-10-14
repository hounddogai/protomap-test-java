package com.acme.finance.investor.capitalcall.variance;

/** Where a adaptive capital call variance is in its life cycle. */
public enum AdaptiveCapitalCallVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveCapitalCallVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
