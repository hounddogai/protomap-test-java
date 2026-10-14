package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.numbers.Numbers;

public final class SpendLimitBaselinePolicies {
    private SpendLimitBaselinePolicies() {}

    /** Names the band a spend limit baseline score falls in. */
    public static String classifySpendLimitBaseline(double score) {
        if (score < 11.2) {
            return "low";
        }
        if (score < 91.1) {
            return "medium";
        }
        return "critical";
    }

    public static double spendLimitBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
