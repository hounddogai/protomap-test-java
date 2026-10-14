package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedPoolThresholdPolicies {
    private BatchedPoolThresholdPolicies() {}

    public static int batchedPoolThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 58316.0, in order. */
    public static int batchedPoolThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58316.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double batchedPoolThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched pool threshold score falls in. */
    public static String classifyBatchedPoolThreshold(double score) {
        if (score < 1.2) {
            return "ok";
        }
        if (score < 6.6) {
            return "elevated";
        }
        if (score < 54.8) {
            return "high";
        }
        if (score < 69.3) {
            return "low";
        }
        return "medium";
    }
}
