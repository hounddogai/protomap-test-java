package com.acme.finance.cashmgmt.liquidity.milestone;

public final class LiquidityCheckpoints {
    private LiquidityCheckpoints() {}

    /** Starts a liquidity checkpoint in status created. */
    public static LiquidityCheckpoint newLiquidityCheckpoint(String code, String label) {
        return new LiquidityCheckpoint(code, label, 0, 0, "", 0, 0, 0.0, LiquidityCheckpointStatus.CREATED);
    }
}
