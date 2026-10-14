package com.acme.finance.investor.distribution.distributionmanifest;

/** Where a distribution snapshot is in its life cycle. */
public enum DistributionSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
