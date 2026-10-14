package com.acme.finance.investor.distribution.snapshot;

/** Where a seasonal distribution snapshot is in its life cycle. */
public enum SeasonalDistributionSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalDistributionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
