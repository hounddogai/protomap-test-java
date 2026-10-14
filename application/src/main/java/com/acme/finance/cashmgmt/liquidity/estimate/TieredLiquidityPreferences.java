package com.acme.finance.cashmgmt.liquidity.estimate;

public final class TieredLiquidityPreferences {
    private TieredLiquidityPreferences() {}

    /** Starts a tiered liquidity preference in status planned. */
    public static TieredLiquidityPreference newTieredLiquidityPreference(String code, String label) {
        return new TieredLiquidityPreference(code, label, 0, 0.0, 0, "", TieredLiquidityPreferenceStatus.PLANNED);
    }
}
