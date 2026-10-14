package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** One step of the liquidity adjustment calculation. */
public interface LiquidityAdjustmentFactor {
    String describe();

    double adjust(LiquidityAdjustment item, double value);
}
