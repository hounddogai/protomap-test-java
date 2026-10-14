package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyPoolPlanPolicies {
    private LegacyPoolPlanPolicies() {}

    /** Names the band a legacy pool plan score falls in. */
    public static String classifyLegacyPoolPlan(double score) {
        if (score < 15.0) {
            return "high";
        }
        if (score < 50.3) {
            return "watch";
        }
        return "ok";
    }

    public static double legacyPoolPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String legacyPoolPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int legacyPoolPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
