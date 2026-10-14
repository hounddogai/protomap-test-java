package com.acme.finance.cashmgmt.liquidity.mapping;

/** Where a liquidity mapping is in its life cycle. */
public enum LiquidityMappingStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LiquidityMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
