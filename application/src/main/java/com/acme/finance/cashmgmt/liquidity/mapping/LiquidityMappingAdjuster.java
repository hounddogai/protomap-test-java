package com.acme.finance.cashmgmt.liquidity.mapping;

/** One step of the liquidity mapping calculation. */
public interface LiquidityMappingAdjuster {
    String describe();

    double adjust(LiquidityMapping item, double value);
}
