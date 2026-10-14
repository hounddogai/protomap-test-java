package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryRatingPlanPolicies {
    private PrimaryRatingPlanPolicies() {}

    public static double primaryRatingPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a primary rating plan score falls in. */
    public static String classifyPrimaryRatingPlan(double score) {
        if (score < 21.3) {
            return "high";
        }
        if (score < 50.9) {
            return "low";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 34094.0, in order. */
    public static int primaryRatingPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34094.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
