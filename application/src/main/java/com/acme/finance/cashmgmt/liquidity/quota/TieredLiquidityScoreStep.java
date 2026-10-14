package com.acme.finance.cashmgmt.liquidity.quota;

/** One step of the tiered liquidity score calculation. */
public interface TieredLiquidityScoreStep {
    String describe();

    double adjust(TieredLiquidityScore item, double value);
}
