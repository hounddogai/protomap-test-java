package com.acme.finance.cashmgmt.liquidity.milestone;

/** Where a liquidity checkpoint is in its life cycle. */
public enum LiquidityCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LiquidityCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
