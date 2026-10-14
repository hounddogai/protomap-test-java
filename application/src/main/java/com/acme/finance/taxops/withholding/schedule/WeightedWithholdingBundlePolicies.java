package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedWithholdingBundlePolicies {
    private WeightedWithholdingBundlePolicies() {}

    public static int weightedWithholdingBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a weighted withholding bundle score falls in. */
    public static String classifyWeightedWithholdingBundle(double score) {
        if (score < 50.7) {
            return "medium";
        }
        if (score < 52.6) {
            return "critical";
        }
        if (score < 57.5) {
            return "low";
        }
        if (score < 99.0) {
            return "watch";
        }
        return "ok";
    }

    public static String weightedWithholdingBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double weightedWithholdingBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
