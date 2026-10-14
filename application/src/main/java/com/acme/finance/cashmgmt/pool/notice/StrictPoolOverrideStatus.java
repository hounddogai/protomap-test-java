package com.acme.finance.cashmgmt.pool.notice;

/** Where a strict pool override is in its life cycle. */
public enum StrictPoolOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictPoolOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
