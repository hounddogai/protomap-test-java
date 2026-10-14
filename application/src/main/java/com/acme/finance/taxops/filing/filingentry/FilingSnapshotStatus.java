package com.acme.finance.taxops.filing.filingentry;

/** Where a filing snapshot is in its life cycle. */
public enum FilingSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FilingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
