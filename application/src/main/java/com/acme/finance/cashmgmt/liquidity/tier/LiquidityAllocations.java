package com.acme.finance.cashmgmt.liquidity.tier;

public final class LiquidityAllocations {
    private LiquidityAllocations() {}

    /** Starts a liquidity allocation in status planned. */
    public static LiquidityAllocation newLiquidityAllocation(String code, String name) {
        return new LiquidityAllocation(code, name, "", "", 0.0, 0, LiquidityAllocationStatus.PLANNED);
    }
}
