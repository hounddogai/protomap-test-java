package com.acme.finance.leasing.rightofuse.budget;

/** Where a fallback right of use segment is in its life cycle. */
public enum FallbackRightOfUseSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackRightOfUseSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
