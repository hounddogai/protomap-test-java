package com.acme.finance.cashmgmt.liquidity.quota;

public final class LiquiditySnapshots {
    private LiquiditySnapshots() {}

    /** Starts a liquidity snapshot in status open. */
    public static LiquiditySnapshot newLiquiditySnapshot(String code, String label) {
        return new LiquiditySnapshot(code, label, 0, 0.0, 0.0, "", "", "", 0.0, LiquiditySnapshotStatus.OPEN);
    }
}
