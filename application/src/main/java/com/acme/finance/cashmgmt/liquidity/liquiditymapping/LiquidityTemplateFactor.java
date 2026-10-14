package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** One step of the liquidity template calculation. */
public interface LiquidityTemplateFactor {
    String describe();

    double adjust(LiquidityTemplate item, double value);
}
