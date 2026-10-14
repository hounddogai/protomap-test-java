package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquidityRollupPolicies {
    private LiquidityRollupPolicies() {}

    /** Names the band a liquidity rollup score falls in. */
    public static String classifyLiquidityRollup(double score) {
        if (score < 72.1) {
            return "critical";
        }
        if (score < 80.3) {
            return "elevated";
        }
        if (score < 85.5) {
            return "medium";
        }
        if (score < 96.5) {
            return "watch";
        }
        return "ok";
    }

    public static int liquidityRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double liquidityRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
