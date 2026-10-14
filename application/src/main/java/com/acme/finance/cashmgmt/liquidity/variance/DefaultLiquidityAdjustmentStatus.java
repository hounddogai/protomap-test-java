package com.acme.finance.cashmgmt.liquidity.variance;

/** Where a default liquidity adjustment is in its life cycle. */
public enum DefaultLiquidityAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultLiquidityAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
