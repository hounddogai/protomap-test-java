package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public final class WeightedLiquidityProfiles {
    private WeightedLiquidityProfiles() {}

    /** Starts a weighted liquidity profile in status draft. */
    public static WeightedLiquidityProfile newWeightedLiquidityProfile(String code, String name) {
        return new WeightedLiquidityProfile(
                code,
                name,
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                0.0,
                WeightedLiquidityProfileStatus.DRAFT);
    }
}
