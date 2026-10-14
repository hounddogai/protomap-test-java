package com.acme.finance.regreport.filing.quota;

import java.util.List;

public final class FilingPlanPolicies {
    private FilingPlanPolicies() {}

    /** Names the band a filing plan score falls in. */
    public static String classifyFilingPlan(double score) {
        if (score < 16.3) {
            return "critical";
        }
        if (score < 17.5) {
            return "elevated";
        }
        if (score < 44.7) {
            return "watch";
        }
        if (score < 93.5) {
            return "low";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 44354.0, in order. */
    public static int filingPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44354.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
