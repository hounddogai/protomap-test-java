package com.acme.finance.cashmgmt.liquidity.quota;

/** Where a tiered liquidity score is in its life cycle. */
public enum TieredLiquidityScoreStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredLiquidityScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
