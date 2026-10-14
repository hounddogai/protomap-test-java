package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RollingPolicyBreachMetricPolicies {
    private RollingPolicyBreachMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 91925.0, in order. */
    public static int rollingPolicyBreachMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91925.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String rollingPolicyBreachMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a rolling policy breach metric score falls in. */
    public static String classifyRollingPolicyBreachMetric(double score) {
        if (score < 1.8) {
            return "high";
        }
        if (score < 10.5) {
            return "elevated";
        }
        if (score < 25.8) {
            return "medium";
        }
        if (score < 81.4) {
            return "low";
        }
        return "critical";
    }
}
