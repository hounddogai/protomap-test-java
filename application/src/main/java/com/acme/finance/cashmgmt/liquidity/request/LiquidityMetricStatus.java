package com.acme.finance.cashmgmt.liquidity.request;

/** Where a liquidity metric is in its life cycle. */
public enum LiquidityMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LiquidityMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
