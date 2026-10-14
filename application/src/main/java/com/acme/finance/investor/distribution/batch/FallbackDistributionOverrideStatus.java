package com.acme.finance.investor.distribution.batch;

/** Where a fallback distribution override is in its life cycle. */
public enum FallbackDistributionOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackDistributionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
