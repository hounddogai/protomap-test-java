package com.acme.finance.closeops.elimination.rule;

import java.util.List;

public final class EliminationPlanPolicies {
    private EliminationPlanPolicies() {}

    /** Names the band a elimination plan score falls in. */
    public static String classifyEliminationPlan(double score) {
        if (score < 33.5) {
            return "high";
        }
        if (score < 72.0) {
            return "medium";
        }
        if (score < 95.1) {
            return "elevated";
        }
        if (score < 99.1) {
            return "minimal";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 23071.0, in order. */
    public static int eliminationPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23071.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int eliminationPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
