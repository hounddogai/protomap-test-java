package com.acme.finance.cashmgmt.liquidity.overrideitem;

/** Where a capped liquidity rollup is in its life cycle. */
public enum CappedLiquidityRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedLiquidityRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
