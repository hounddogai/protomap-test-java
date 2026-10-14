package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedAllocationEstimatePolicies {
    private WeightedAllocationEstimatePolicies() {}

    public static int weightedAllocationEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a weighted allocation estimate score falls in. */
    public static String classifyWeightedAllocationEstimate(double score) {
        if (score < 55.3) {
            return "low";
        }
        if (score < 66.0) {
            return "ok";
        }
        if (score < 71.1) {
            return "high";
        }
        return "critical";
    }

    public static double weightedAllocationEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedAllocationEstimate() {
        Policy policy = Retries.defaultPolicy("weighted-allocation-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
