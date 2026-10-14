package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** Where a manual liquidity metric is in its life cycle. */
public enum ManualLiquidityMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualLiquidityMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
