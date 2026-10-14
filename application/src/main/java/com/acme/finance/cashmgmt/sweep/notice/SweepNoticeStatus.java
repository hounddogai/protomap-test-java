package com.acme.finance.cashmgmt.sweep.notice;

/** Where a sweep notice is in its life cycle. */
public enum SweepNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SweepNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
