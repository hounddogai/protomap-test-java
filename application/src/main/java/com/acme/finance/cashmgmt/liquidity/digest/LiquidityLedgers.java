package com.acme.finance.cashmgmt.liquidity.digest;

public final class LiquidityLedgers {
    private LiquidityLedgers() {}

    /** Starts a liquidity ledger in status proposed. */
    public static LiquidityLedger newLiquidityLedger(String code, String title) {
        return new LiquidityLedger(code, title, 0, 0, 0.0, 0.0, 0, 0, "", "", LiquidityLedgerStatus.PROPOSED);
    }
}
