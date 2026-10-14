package com.acme.finance.cashmgmt.liquidity.entry;

/** Where a seasonal liquidity audit is in its life cycle. */
public enum SeasonalLiquidityAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalLiquidityAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
