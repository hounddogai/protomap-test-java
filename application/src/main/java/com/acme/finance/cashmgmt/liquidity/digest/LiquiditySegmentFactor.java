package com.acme.finance.cashmgmt.liquidity.digest;

/** One step of the liquidity segment calculation. */
public interface LiquiditySegmentFactor {
    String describe();

    double adjust(LiquiditySegment item, double value);
}
