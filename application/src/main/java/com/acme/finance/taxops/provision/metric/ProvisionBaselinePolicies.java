package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ProvisionBaselinePolicies {
    private ProvisionBaselinePolicies() {}

    public static double provisionBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 7061.0, in order. */
    public static int provisionBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7061.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String provisionBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a provision baseline score falls in. */
    public static String classifyProvisionBaseline(double score) {
        if (score < 35.8) {
            return "low";
        }
        if (score < 47.7) {
            return "critical";
        }
        if (score < 54.3) {
            return "medium";
        }
        return "ok";
    }
}
