package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedCashPositionSegmentPolicies {
    private WeightedCashPositionSegmentPolicies() {}

    public static int weightedCashPositionSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String weightedCashPositionSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double weightedCashPositionSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted cash position segment score falls in. */
    public static String classifyWeightedCashPositionSegment(double score) {
        if (score < 5.5) {
            return "low";
        }
        if (score < 12.6) {
            return "elevated";
        }
        if (score < 66.4) {
            return "high";
        }
        if (score < 91.8) {
            return "minimal";
        }
        return "watch";
    }
}
