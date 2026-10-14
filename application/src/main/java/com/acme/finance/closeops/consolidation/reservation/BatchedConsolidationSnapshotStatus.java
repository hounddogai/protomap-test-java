package com.acme.finance.closeops.consolidation.reservation;

/** Where a batched consolidation snapshot is in its life cycle. */
public enum BatchedConsolidationSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedConsolidationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
