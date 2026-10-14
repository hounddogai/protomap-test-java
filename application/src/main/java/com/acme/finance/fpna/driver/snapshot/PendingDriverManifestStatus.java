package com.acme.finance.fpna.driver.snapshot;

/** Where a pending driver manifest is in its life cycle. */
public enum PendingDriverManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingDriverManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
