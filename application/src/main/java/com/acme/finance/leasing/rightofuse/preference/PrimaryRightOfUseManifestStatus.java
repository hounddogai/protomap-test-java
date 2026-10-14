package com.acme.finance.leasing.rightofuse.preference;

/** Where a primary right of use manifest is in its life cycle. */
public enum PrimaryRightOfUseManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryRightOfUseManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
