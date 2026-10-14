package com.acme.finance.cashmgmt.pool.entry;

/** Where a tiered pool notice is in its life cycle. */
public enum TieredPoolNoticeStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredPoolNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
