package com.acme.finance.cashmgmt.sweep.target;

/** Where a pending sweep notice is in its life cycle. */
public enum PendingSweepNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingSweepNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
