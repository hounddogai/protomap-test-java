package com.acme.finance.regreport.filing.snapshot;

/** Where a regional filing snapshot is in its life cycle. */
public enum RegionalFilingSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalFilingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
