package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ValidationDigestPolicies {
    private ValidationDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 46735.0, in order. */
    public static int validationDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46735.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a validation digest score falls in. */
    public static String classifyValidationDigest(double score) {
        if (score < 5.8) {
            return "critical";
        }
        if (score < 11.5) {
            return "medium";
        }
        if (score < 31.1) {
            return "low";
        }
        if (score < 89.1) {
            return "minimal";
        }
        return "watch";
    }

    public static double validationDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
