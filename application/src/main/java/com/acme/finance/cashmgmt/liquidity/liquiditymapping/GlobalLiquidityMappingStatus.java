package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** Where a global liquidity mapping is in its life cycle. */
public enum GlobalLiquidityMappingStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalLiquidityMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
