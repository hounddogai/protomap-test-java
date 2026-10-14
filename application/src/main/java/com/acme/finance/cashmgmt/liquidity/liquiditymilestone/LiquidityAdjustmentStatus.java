package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** Where a liquidity adjustment is in its life cycle. */
public enum LiquidityAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LiquidityAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
