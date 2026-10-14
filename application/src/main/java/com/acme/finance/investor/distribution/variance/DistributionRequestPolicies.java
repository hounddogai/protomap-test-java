package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DistributionRequestPolicies {
    private DistributionRequestPolicies() {}

    public static String distributionRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a distribution request score falls in. */
    public static String classifyDistributionRequest(double score) {
        if (score < 38.2) {
            return "minimal";
        }
        if (score < 50.8) {
            return "low";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 27179.0, in order. */
    public static int distributionRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27179.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
