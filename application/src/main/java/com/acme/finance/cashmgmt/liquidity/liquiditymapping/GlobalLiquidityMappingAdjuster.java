package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** One step of the global liquidity mapping calculation. */
public interface GlobalLiquidityMappingAdjuster {
    String describe();

    double adjust(GlobalLiquidityMapping item, double value);
}
