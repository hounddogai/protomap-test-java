package com.acme.finance.investor.distribution.adjustment;

/** Where a distribution tier is in its life cycle. */
public enum DistributionTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
