package com.acme.finance.cashmgmt.liquidity.milestone;

/** One step of the liquidity milestone calculation. */
public interface LiquidityMilestoneFactor {
    String describe();

    double adjust(LiquidityMilestone item, double value);
}
