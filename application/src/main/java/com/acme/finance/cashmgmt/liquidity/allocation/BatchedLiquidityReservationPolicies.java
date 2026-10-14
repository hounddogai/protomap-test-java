package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedLiquidityReservationPolicies {
    private BatchedLiquidityReservationPolicies() {}

    public static int batchedLiquidityReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 13713.0, in order. */
    public static int batchedLiquidityReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13713.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched liquidity reservation score falls in. */
    public static String classifyBatchedLiquidityReservation(double score) {
        if (score < 7.7) {
            return "ok";
        }
        if (score < 17.7) {
            return "low";
        }
        if (score < 37.3) {
            return "elevated";
        }
        if (score < 97.9) {
            return "critical";
        }
        return "medium";
    }

    public static List<String> mergeBatchedLiquidityReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
