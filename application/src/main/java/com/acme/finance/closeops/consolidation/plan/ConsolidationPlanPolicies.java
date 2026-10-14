package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ConsolidationPlanPolicies {
    private ConsolidationPlanPolicies() {}

    public static double consolidationPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a consolidation plan score falls in. */
    public static String classifyConsolidationPlan(double score) {
        if (score < 50.9) {
            return "high";
        }
        if (score < 71.5) {
            return "ok";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 59335.0, in order. */
    public static int consolidationPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59335.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
