package com.acme.finance.cashmgmt.liquidity.entry;

public final class SeasonalLiquidityAuditPolicies {
    private SeasonalLiquidityAuditPolicies() {}

    /** Names the band a seasonal liquidity audit score falls in. */
    public static String classifySeasonalLiquidityAudit(double score) {
        if (score < 48.8) {
            return "elevated";
        }
        if (score < 53.2) {
            return "ok";
        }
        if (score < 96.9) {
            return "low";
        }
        return "minimal";
    }

    public static int seasonalLiquidityAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
