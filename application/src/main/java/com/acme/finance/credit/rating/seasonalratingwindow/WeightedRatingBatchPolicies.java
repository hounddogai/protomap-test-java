package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedRatingBatchPolicies {
    private WeightedRatingBatchPolicies() {}

    public static double weightedRatingBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted rating batch score falls in. */
    public static String classifyWeightedRatingBatch(double score) {
        if (score < 3.4) {
            return "critical";
        }
        if (score < 49.0) {
            return "low";
        }
        return "ok";
    }

    public static String weightedRatingBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
