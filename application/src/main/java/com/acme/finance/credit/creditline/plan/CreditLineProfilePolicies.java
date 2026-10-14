package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class CreditLineProfilePolicies {
    private CreditLineProfilePolicies() {}

    /** Names the band a credit line profile score falls in. */
    public static String classifyCreditLineProfile(double score) {
        if (score < 9.8) {
            return "ok";
        }
        if (score < 38.1) {
            return "watch";
        }
        if (score < 75.8) {
            return "low";
        }
        return "high";
    }

    public static String creditLineProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double creditLineProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
