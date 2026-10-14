package com.acme.finance.cashmgmt.liquidity.request;

/** One step of the liquidity request calculation. */
public interface LiquidityRequestStep {
    String describe();

    double adjust(LiquidityRequest item, double value);
}
