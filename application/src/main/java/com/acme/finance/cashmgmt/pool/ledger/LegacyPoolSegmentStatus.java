package com.acme.finance.cashmgmt.pool.ledger;

/** Where a legacy pool segment is in its life cycle. */
public enum LegacyPoolSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyPoolSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
