package com.acme.finance.cashmgmt.liquidity.liquiditytier;

public final class ManualLiquiditySchedulePolicies {
    private ManualLiquiditySchedulePolicies() {}

    public static int manualLiquidityScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a manual liquidity schedule score falls in. */
    public static String classifyManualLiquiditySchedule(double score) {
        if (score < 46.2) {
            return "low";
        }
        if (score < 74.8) {
            return "medium";
        }
        if (score < 95.7) {
            return "ok";
        }
        return "critical";
    }
}
