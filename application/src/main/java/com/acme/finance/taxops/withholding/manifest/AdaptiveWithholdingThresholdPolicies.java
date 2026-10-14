package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveWithholdingThresholdPolicies {
    private AdaptiveWithholdingThresholdPolicies() {}

    /** Names the band a adaptive withholding threshold score falls in. */
    public static String classifyAdaptiveWithholdingThreshold(double score) {
        if (score < 19.2) {
            return "ok";
        }
        if (score < 46.5) {
            return "high";
        }
        if (score < 80.1) {
            return "low";
        }
        return "watch";
    }

    public static int adaptiveWithholdingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double adaptiveWithholdingThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
