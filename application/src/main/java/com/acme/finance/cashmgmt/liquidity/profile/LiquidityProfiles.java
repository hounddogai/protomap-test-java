package com.acme.finance.cashmgmt.liquidity.profile;

public final class LiquidityProfiles {
    private LiquidityProfiles() {}

    /** Starts a liquidity profile in status open. */
    public static LiquidityProfile newLiquidityProfile(String code, String title) {
        return new LiquidityProfile(code, title, "", 0, 0, "", false, 0.0, 0.0, 0.0, LiquidityProfileStatus.OPEN);
    }
}
