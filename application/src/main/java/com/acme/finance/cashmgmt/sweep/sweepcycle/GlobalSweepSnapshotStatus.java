package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** Where a global sweep snapshot is in its life cycle. */
public enum GlobalSweepSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalSweepSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
