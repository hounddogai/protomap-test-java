package com.acme.finance.closeops.consolidation.target;

/** Where a consolidation snapshot is in its life cycle. */
public enum ConsolidationSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ConsolidationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
