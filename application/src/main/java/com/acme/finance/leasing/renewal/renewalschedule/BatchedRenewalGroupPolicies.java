package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedRenewalGroupPolicies {
    private BatchedRenewalGroupPolicies() {}

    /** Names the band a batched renewal group score falls in. */
    public static String classifyBatchedRenewalGroup(double score) {
        if (score < 43.3) {
            return "high";
        }
        if (score < 44.2) {
            return "low";
        }
        if (score < 67.6) {
            return "elevated";
        }
        return "critical";
    }

    public static String batchedRenewalGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int batchedRenewalGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
