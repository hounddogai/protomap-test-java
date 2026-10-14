package com.acme.finance.fpna.driver.snapshot;

/** Where a adaptive driver snapshot is in its life cycle. */
public enum AdaptiveDriverSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveDriverSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
