package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** Where a allocation segment is in its life cycle. */
public enum AllocationSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AllocationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
