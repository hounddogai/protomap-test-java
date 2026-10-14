package com.acme.finance.cashmgmt.liquidity.milestone;

/** One step of the global liquidity ledger calculation. */
public interface GlobalLiquidityLedgerAdjuster {
    String describe();

    double adjust(GlobalLiquidityLedger item, double value);
}
