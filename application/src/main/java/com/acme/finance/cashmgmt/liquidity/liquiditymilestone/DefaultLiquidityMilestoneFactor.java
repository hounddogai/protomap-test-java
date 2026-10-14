package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** One step of the default liquidity milestone calculation. */
public interface DefaultLiquidityMilestoneFactor {
    String describe();

    double adjust(DefaultLiquidityMilestone item, double value);
}
