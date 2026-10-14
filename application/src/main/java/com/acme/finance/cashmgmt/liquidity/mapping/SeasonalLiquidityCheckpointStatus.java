package com.acme.finance.cashmgmt.liquidity.mapping;

/** Where a seasonal liquidity checkpoint is in its life cycle. */
public enum SeasonalLiquidityCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalLiquidityCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
