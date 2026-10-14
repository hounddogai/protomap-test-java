package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.HashMap;

public final class LegacyLiquidityTiers {
    private LegacyLiquidityTiers() {}

    /** Starts a legacy liquidity tier in status requested. */
    public static LegacyLiquidityTier newLegacyLiquidityTier(String code, String name) {
        return new LegacyLiquidityTier(
                code,
                name,
                new HashMap<>(),
                0,
                "",
                0.0,
                0.0,
                LegacyLiquidityTierStatus.REQUESTED);
    }
}
