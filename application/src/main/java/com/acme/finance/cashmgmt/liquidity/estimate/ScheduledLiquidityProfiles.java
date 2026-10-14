package com.acme.finance.cashmgmt.liquidity.estimate;

public final class ScheduledLiquidityProfiles {
    private ScheduledLiquidityProfiles() {}

    /** Starts a scheduled liquidity profile in status new. */
    public static ScheduledLiquidityProfile newScheduledLiquidityProfile(String code, String name) {
        return new ScheduledLiquidityProfile(code, name, false, 0, "", "", 0.0, ScheduledLiquidityProfileStatus.NEW);
    }
}
