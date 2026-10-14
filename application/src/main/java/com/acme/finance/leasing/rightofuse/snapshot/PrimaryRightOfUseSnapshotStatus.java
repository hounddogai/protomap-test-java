package com.acme.finance.leasing.rightofuse.snapshot;

/** Where a primary right of use snapshot is in its life cycle. */
public enum PrimaryRightOfUseSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryRightOfUseSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
