package com.acme.finance.cashmgmt.liquidity.digest;

/** Where a liquidity segment is in its life cycle. */
public enum LiquiditySegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LiquiditySegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
