package com.acme.finance.cashmgmt.liquidity.target;

public final class LiquidityScores {
    private LiquidityScores() {}

    /** Starts a liquidity score in status requested. */
    public static LiquidityScore newLiquidityScore(String code, String name) {
        return new LiquidityScore(code, name, "", "", 0, 0, LiquidityScoreStatus.REQUESTED);
    }
}
