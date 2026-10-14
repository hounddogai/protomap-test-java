package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedCashPositionRecordPolicies {
    private BatchedCashPositionRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 91250.0, in order. */
    public static int batchedCashPositionRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91250.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int batchedCashPositionRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static double batchedCashPositionRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched cash position record score falls in. */
    public static String classifyBatchedCashPositionRecord(double score) {
        if (score < 9.7) {
            return "high";
        }
        if (score < 28.7) {
            return "low";
        }
        if (score < 47.8) {
            return "medium";
        }
        if (score < 56.5) {
            return "minimal";
        }
        return "watch";
    }
}
