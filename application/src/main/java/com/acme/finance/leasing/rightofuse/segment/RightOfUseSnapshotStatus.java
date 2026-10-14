package com.acme.finance.leasing.rightofuse.segment;

/** Where a right of use snapshot is in its life cycle. */
public enum RightOfUseSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RightOfUseSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
