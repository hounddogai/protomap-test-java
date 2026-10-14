package com.acme.finance.cashmgmt.liquidity.quota;

public final class LiquidityEntries {
    private LiquidityEntries() {}

    /** Starts a liquidity entry in status requested. */
    public static LiquidityEntry newLiquidityEntry(String code, String title) {
        return new LiquidityEntry(code, title, 0.0, "", 0, LiquidityEntryStatus.REQUESTED);
    }
}
