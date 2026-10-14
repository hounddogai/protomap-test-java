package com.acme.finance.cashmgmt.liquidity.draft;

/** One step of the liquidity draft calculation. */
public interface LiquidityDraftFactor {
    String describe();

    double adjust(LiquidityDraft item, double value);
}
