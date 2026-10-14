package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquiditySnapshotPolicies {
    private LiquiditySnapshotPolicies() {}

    /** Names the band a liquidity snapshot score falls in. */
    public static String classifyLiquiditySnapshot(double score) {
        if (score < 33.2) {
            return "high";
        }
        if (score < 65.1) {
            return "minimal";
        }
        return "low";
    }

    public static String liquiditySnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double liquiditySnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int liquiditySnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
