package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;

public final class DefaultVarianceTargetPolicies {
    private DefaultVarianceTargetPolicies() {}

    public static int defaultVarianceTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a default variance target score falls in. */
    public static String classifyDefaultVarianceTarget(double score) {
        if (score < 1.7) {
            return "minimal";
        }
        if (score < 19.3) {
            return "critical";
        }
        if (score < 42.8) {
            return "ok";
        }
        if (score < 90.3) {
            return "high";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 8698.0, in order. */
    public static int defaultVarianceTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8698.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
