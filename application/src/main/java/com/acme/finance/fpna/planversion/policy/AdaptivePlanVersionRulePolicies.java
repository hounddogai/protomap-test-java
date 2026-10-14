package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptivePlanVersionRulePolicies {
    private AdaptivePlanVersionRulePolicies() {}

    /** Counts how many amounts fit in a budget of 33370.0, in order. */
    public static int adaptivePlanVersionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33370.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double adaptivePlanVersionRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String adaptivePlanVersionRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
