package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedRightOfUseDraftPolicies {
    private BatchedRightOfUseDraftPolicies() {}

    public static int batchedRightOfUseDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a batched right of use draft score falls in. */
    public static String classifyBatchedRightOfUseDraft(double score) {
        if (score < 10.7) {
            return "minimal";
        }
        if (score < 16.5) {
            return "medium";
        }
        if (score < 39.4) {
            return "watch";
        }
        if (score < 57.9) {
            return "high";
        }
        return "ok";
    }

    public static double batchedRightOfUseDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedRightOfUseDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
