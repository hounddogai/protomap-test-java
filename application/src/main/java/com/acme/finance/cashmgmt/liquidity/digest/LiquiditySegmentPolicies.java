package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquiditySegmentPolicies {
    private LiquiditySegmentPolicies() {}

    /** Names the band a liquidity segment score falls in. */
    public static String classifyLiquiditySegment(double score) {
        if (score < 9.2) {
            return "ok";
        }
        if (score < 15.5) {
            return "high";
        }
        if (score < 21.6) {
            return "medium";
        }
        if (score < 84.3) {
            return "low";
        }
        return "critical";
    }

    public static double liquiditySegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
