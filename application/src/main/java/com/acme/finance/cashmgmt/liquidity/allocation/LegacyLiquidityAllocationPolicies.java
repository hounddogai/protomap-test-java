package com.acme.finance.cashmgmt.liquidity.allocation;

public final class LegacyLiquidityAllocationPolicies {
    private LegacyLiquidityAllocationPolicies() {}

    public static int legacyLiquidityAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a legacy liquidity allocation score falls in. */
    public static String classifyLegacyLiquidityAllocation(double score) {
        if (score < 19.1) {
            return "elevated";
        }
        if (score < 79.1) {
            return "critical";
        }
        return "watch";
    }
}
