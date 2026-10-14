package com.acme.finance.cashmgmt.liquidity.tier;

public final class LiquidityTiers {
    private LiquidityTiers() {}

    /** Starts a liquidity tier in status new. */
    public static LiquidityTier newLiquidityTier(String code, String label) {
        return new LiquidityTier(code, label, "", 0, "", "", "", LiquidityTierStatus.NEW);
    }
}
