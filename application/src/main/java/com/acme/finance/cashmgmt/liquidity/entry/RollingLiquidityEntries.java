package com.acme.finance.cashmgmt.liquidity.entry;

public final class RollingLiquidityEntries {
    private RollingLiquidityEntries() {}

    /** Starts a rolling liquidity entry in status idle. */
    public static RollingLiquidityEntry newRollingLiquidityEntry(String code, String title) {
        return new RollingLiquidityEntry(code, title, "", 0, 0, "", RollingLiquidityEntryStatus.IDLE);
    }
}
