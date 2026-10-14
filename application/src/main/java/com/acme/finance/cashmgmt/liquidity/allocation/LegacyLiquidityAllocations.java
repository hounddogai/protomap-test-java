package com.acme.finance.cashmgmt.liquidity.allocation;

public final class LegacyLiquidityAllocations {
    private LegacyLiquidityAllocations() {}

    /** Starts a legacy liquidity allocation in status created. */
    public static LegacyLiquidityAllocation newLegacyLiquidityAllocation(String code, String title) {
        return new LegacyLiquidityAllocation(
                code,
                title,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                0,
                LegacyLiquidityAllocationStatus.CREATED);
    }
}
