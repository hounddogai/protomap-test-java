package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ProvisionEstimatePolicies {
    private ProvisionEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 59837.0, in order. */
    public static int provisionEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59837.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double provisionEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a provision estimate score falls in. */
    public static String classifyProvisionEstimate(double score) {
        if (score < 45.2) {
            return "ok";
        }
        if (score < 93.2) {
            return "critical";
        }
        return "elevated";
    }
}
