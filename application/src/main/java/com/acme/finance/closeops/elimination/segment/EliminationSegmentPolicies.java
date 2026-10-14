package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationSegmentPolicies {
    private EliminationSegmentPolicies() {}

    public static int eliminationSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a elimination segment score falls in. */
    public static String classifyEliminationSegment(double score) {
        if (score < 47.0) {
            return "elevated";
        }
        if (score < 70.7) {
            return "ok";
        }
        if (score < 89.3) {
            return "medium";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 37335.0, in order. */
    public static int eliminationSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37335.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String eliminationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
