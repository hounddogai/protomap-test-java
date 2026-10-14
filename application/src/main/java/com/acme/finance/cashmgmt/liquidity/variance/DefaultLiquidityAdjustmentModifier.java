package com.acme.finance.cashmgmt.liquidity.variance;

/** One step of the default liquidity adjustment calculation. */
public interface DefaultLiquidityAdjustmentModifier {
    String describe();

    double adjust(DefaultLiquidityAdjustment item, double value);
}
