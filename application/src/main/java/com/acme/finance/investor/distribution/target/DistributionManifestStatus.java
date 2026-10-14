package com.acme.finance.investor.distribution.target;

/** Where a distribution manifest is in its life cycle. */
public enum DistributionManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
