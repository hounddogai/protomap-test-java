package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** One step of the batched liquidity notice calculation. */
public interface BatchedLiquidityNoticeAdjuster {
    String describe();

    double adjust(BatchedLiquidityNotice item, double value);
}
