package com.acme.finance.cashmgmt.liquidity.allocation;

/** One step of the legacy liquidity allocation calculation. */
public interface LegacyLiquidityAllocationAdjuster {
    String describe();

    double adjust(LegacyLiquidityAllocation item, double value);
}
