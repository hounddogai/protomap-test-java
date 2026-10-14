package com.acme.finance.cashmgmt.liquidity.profile;

/** Where a liquidity profile is in its life cycle. */
public enum LiquidityProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LiquidityProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
