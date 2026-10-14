package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StatutoryReturnBundlePolicies {
    private StatutoryReturnBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 88306.0, in order. */
    public static int statutoryReturnBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88306.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a statutory return bundle score falls in. */
    public static String classifyStatutoryReturnBundle(double score) {
        if (score < 29.4) {
            return "elevated";
        }
        if (score < 46.2) {
            return "low";
        }
        return "minimal";
    }

    public static double statutoryReturnBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
