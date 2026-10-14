package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DeferralBudgetPolicies {
    private DeferralBudgetPolicies() {}

    public static double deferralBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a deferral budget score falls in. */
    public static String classifyDeferralBudget(double score) {
        if (score < 77.5) {
            return "minimal";
        }
        if (score < 89.6) {
            return "low";
        }
        return "high";
    }

    public static String deferralBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 46094.0, in order. */
    public static int deferralBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46094.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
