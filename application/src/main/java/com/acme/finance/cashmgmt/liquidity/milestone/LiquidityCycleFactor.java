package com.acme.finance.cashmgmt.liquidity.milestone;

/** One step of the liquidity cycle calculation. */
public interface LiquidityCycleFactor {
    String describe();

    double adjust(LiquidityCycle item, double value);
}
