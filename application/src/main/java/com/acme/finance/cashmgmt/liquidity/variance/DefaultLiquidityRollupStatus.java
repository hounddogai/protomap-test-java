package com.acme.finance.cashmgmt.liquidity.variance;

/** Where a default liquidity rollup is in its life cycle. */
public enum DefaultLiquidityRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultLiquidityRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
