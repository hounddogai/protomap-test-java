package com.acme.finance.closeops.elimination.segment;

/** Where a elimination segment is in its life cycle. */
public enum EliminationSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    EliminationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
