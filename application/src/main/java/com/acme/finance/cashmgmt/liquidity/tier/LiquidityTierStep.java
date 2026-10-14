package com.acme.finance.cashmgmt.liquidity.tier;

/** One step of the liquidity tier calculation. */
public interface LiquidityTierStep {
    String describe();

    double adjust(LiquidityTier item, double value);
}
