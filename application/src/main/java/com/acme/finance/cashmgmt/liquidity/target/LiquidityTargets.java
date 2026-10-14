package com.acme.finance.cashmgmt.liquidity.target;

public final class LiquidityTargets {
    private LiquidityTargets() {}

    /** Starts a liquidity target in status requested. */
    public static LiquidityTarget newLiquidityTarget(String code, String name) {
        return new LiquidityTarget(code, name, "", "", 0, 0, 0.0, 0.0, LiquidityTargetStatus.REQUESTED);
    }
}
