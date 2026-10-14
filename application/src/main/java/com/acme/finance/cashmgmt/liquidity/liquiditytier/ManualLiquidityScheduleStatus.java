package com.acme.finance.cashmgmt.liquidity.liquiditytier;

/** Where a manual liquidity schedule is in its life cycle. */
public enum ManualLiquidityScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualLiquidityScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
