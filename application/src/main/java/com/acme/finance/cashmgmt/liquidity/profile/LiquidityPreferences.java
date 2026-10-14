package com.acme.finance.cashmgmt.liquidity.profile;

public final class LiquidityPreferences {
    private LiquidityPreferences() {}

    /** Starts a liquidity preference in status new. */
    public static LiquidityPreference newLiquidityPreference(String code, String name) {
        return new LiquidityPreference(code, name, "", "", 0, LiquidityPreferenceStatus.NEW);
    }
}
