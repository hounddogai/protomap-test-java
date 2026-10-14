package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingLiquidityGroupPolicies {
    private RollingLiquidityGroupPolicies() {}

    /** Names the band a rolling liquidity group score falls in. */
    public static String classifyRollingLiquidityGroup(double score) {
        if (score < 71.5) {
            return "low";
        }
        if (score < 76.9) {
            return "medium";
        }
        if (score < 89.6) {
            return "high";
        }
        return "ok";
    }

    public static int rollingLiquidityGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String rollingLiquidityGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
