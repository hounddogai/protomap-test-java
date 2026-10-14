package com.acme.finance.cashmgmt.liquidity.entry;

/** Where a seasonal liquidity metric is in its life cycle. */
public enum SeasonalLiquidityMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalLiquidityMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
