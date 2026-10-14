package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedCashPositionAllocationPolicies {
    private BatchedCashPositionAllocationPolicies() {}

    public static String batchedCashPositionAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int batchedCashPositionAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a batched cash position allocation score falls in. */
    public static String classifyBatchedCashPositionAllocation(double score) {
        if (score < 32.8) {
            return "watch";
        }
        if (score < 66.2) {
            return "critical";
        }
        if (score < 73.4) {
            return "high";
        }
        return "elevated";
    }
}
