package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineMetricPolicies {
    private CreditLineMetricPolicies() {}

    public static double creditLineMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a credit line metric score falls in. */
    public static String classifyCreditLineMetric(double score) {
        if (score < 35.3) {
            return "high";
        }
        if (score < 52.6) {
            return "critical";
        }
        if (score < 91.3) {
            return "elevated";
        }
        if (score < 95.8) {
            return "minimal";
        }
        return "ok";
    }

    public static String creditLineMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 61112.0, in order. */
    public static int creditLineMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61112.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
