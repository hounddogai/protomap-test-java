package com.acme.finance.closeops.consolidation.snapshot;

/** Where a regional consolidation snapshot is in its life cycle. */
public enum RegionalConsolidationSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalConsolidationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
