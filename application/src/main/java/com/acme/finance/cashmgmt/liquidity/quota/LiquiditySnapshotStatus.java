package com.acme.finance.cashmgmt.liquidity.quota;

/** Where a liquidity snapshot is in its life cycle. */
public enum LiquiditySnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LiquiditySnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
