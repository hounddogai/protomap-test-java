package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitMetricPolicies {
    private SpendLimitMetricPolicies() {}

    /** Names the band a spend limit metric score falls in. */
    public static String classifySpendLimitMetric(double score) {
        if (score < 40.9) {
            return "ok";
        }
        if (score < 51.8) {
            return "critical";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 62239.0, in order. */
    public static int spendLimitMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62239.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double spendLimitMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
