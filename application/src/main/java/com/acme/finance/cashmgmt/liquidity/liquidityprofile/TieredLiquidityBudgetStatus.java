package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

/** Where a tiered liquidity budget is in its life cycle. */
public enum TieredLiquidityBudgetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredLiquidityBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
