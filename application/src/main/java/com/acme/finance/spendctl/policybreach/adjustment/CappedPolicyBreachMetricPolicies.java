package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedPolicyBreachMetricPolicies {
    private CappedPolicyBreachMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 3740.0, in order. */
    public static int cappedPolicyBreachMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3740.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double cappedPolicyBreachMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a capped policy breach metric score falls in. */
    public static String classifyCappedPolicyBreachMetric(double score) {
        if (score < 12.9) {
            return "elevated";
        }
        if (score < 15.3) {
            return "minimal";
        }
        if (score < 29.8) {
            return "ok";
        }
        return "critical";
    }
}
