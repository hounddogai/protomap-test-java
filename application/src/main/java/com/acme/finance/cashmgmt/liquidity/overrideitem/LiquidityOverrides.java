package com.acme.finance.cashmgmt.liquidity.overrideitem;

public final class LiquidityOverrides {
    private LiquidityOverrides() {}

    /** Starts a liquidity override in status requested. */
    public static LiquidityOverride newLiquidityOverride(String code, String title) {
        return new LiquidityOverride(code, title, "", 0.0, 0, LiquidityOverrideStatus.REQUESTED);
    }
}
