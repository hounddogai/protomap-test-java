package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class NavThresholdPolicies {
    private NavThresholdPolicies() {}

    /** Names the band a nav threshold score falls in. */
    public static String classifyNavThreshold(double score) {
        if (score < 1.3) {
            return "ok";
        }
        if (score < 4.2) {
            return "elevated";
        }
        if (score < 74.7) {
            return "minimal";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 5551.0, in order. */
    public static int navThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5551.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double navThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
