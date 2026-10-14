package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedRatingAdjustmentPolicies {
    private BatchedRatingAdjustmentPolicies() {}

    public static int batchedRatingAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a batched rating adjustment score falls in. */
    public static String classifyBatchedRatingAdjustment(double score) {
        if (score < 43.4) {
            return "ok";
        }
        if (score < 46.4) {
            return "high";
        }
        return "low";
    }

    public static double batchedRatingAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.05;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
