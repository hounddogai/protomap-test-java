package com.acme.finance.cashmgmt.liquidity.estimate;

/** Where a tiered liquidity preference is in its life cycle. */
public enum TieredLiquidityPreferenceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredLiquidityPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
