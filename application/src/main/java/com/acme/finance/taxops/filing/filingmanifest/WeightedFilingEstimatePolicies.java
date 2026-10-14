package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedFilingEstimatePolicies {
    private WeightedFilingEstimatePolicies() {}

    public static String weightedFilingEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a weighted filing estimate score falls in. */
    public static String classifyWeightedFilingEstimate(double score) {
        if (score < 80.2) {
            return "watch";
        }
        if (score < 86.3) {
            return "critical";
        }
        if (score < 98.1) {
            return "medium";
        }
        return "high";
    }

    public static int weightedFilingEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double weightedFilingEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
