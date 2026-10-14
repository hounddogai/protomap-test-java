package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;

public final class PlanVersionEstimatePolicies {
    private PlanVersionEstimatePolicies() {}

    /** Names the band a plan version estimate score falls in. */
    public static String classifyPlanVersionEstimate(double score) {
        if (score < 14.4) {
            return "high";
        }
        if (score < 49.1) {
            return "ok";
        }
        if (score < 57.0) {
            return "medium";
        }
        if (score < 97.3) {
            return "watch";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 80175.0, in order. */
    public static int planVersionEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80175.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int planVersionEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
