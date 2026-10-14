package com.acme.finance.fpna.planversion.rollup;

import java.util.List;

public final class PlanVersionAssignmentPolicies {
    private PlanVersionAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 29251.0, in order. */
    public static int planVersionAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29251.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int planVersionAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a plan version assignment score falls in. */
    public static String classifyPlanVersionAssignment(double score) {
        if (score < 1.3) {
            return "minimal";
        }
        if (score < 3.6) {
            return "watch";
        }
        if (score < 14.0) {
            return "low";
        }
        if (score < 48.3) {
            return "ok";
        }
        return "critical";
    }
}
