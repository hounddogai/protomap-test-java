package com.acme.finance.cashmgmt.liquidity.group;

/** One step of the capped liquidity digest calculation. */
public interface CappedLiquidityDigestModifier {
    String describe();

    double adjust(CappedLiquidityDigest item, double value);
}
