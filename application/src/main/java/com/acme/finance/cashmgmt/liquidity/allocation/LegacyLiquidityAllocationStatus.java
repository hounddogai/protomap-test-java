package com.acme.finance.cashmgmt.liquidity.allocation;

/** Where a legacy liquidity allocation is in its life cycle. */
public enum LegacyLiquidityAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyLiquidityAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
