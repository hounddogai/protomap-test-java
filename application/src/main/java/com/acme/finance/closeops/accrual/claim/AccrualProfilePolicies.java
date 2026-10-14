package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AccrualProfilePolicies {
    private AccrualProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 63329.0, in order. */
    public static int accrualProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63329.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double accrualProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a accrual profile score falls in. */
    public static String classifyAccrualProfile(double score) {
        if (score < 9.0) {
            return "elevated";
        }
        if (score < 65.8) {
            return "minimal";
        }
        if (score < 86.3) {
            return "watch";
        }
        if (score < 99.7) {
            return "ok";
        }
        return "high";
    }

    public static String accrualProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
