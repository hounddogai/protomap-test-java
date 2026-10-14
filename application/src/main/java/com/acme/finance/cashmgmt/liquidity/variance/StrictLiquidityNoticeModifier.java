package com.acme.finance.cashmgmt.liquidity.variance;

/** One step of the strict liquidity notice calculation. */
public interface StrictLiquidityNoticeModifier {
    String describe();

    double adjust(StrictLiquidityNotice item, double value);
}
