package com.acme.finance.leasing.lease.bundle;

/** Where a lease bundle is in its life cycle. */
public enum LeaseBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LeaseBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
