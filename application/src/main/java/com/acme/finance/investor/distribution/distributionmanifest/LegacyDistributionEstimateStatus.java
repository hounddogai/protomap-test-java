package com.acme.finance.investor.distribution.distributionmanifest;

/** Where a legacy distribution estimate is in its life cycle. */
public enum LegacyDistributionEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyDistributionEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
