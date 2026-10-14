package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientCapitalCallThresholdPolicies {
    private LenientCapitalCallThresholdPolicies() {}

    public static String lenientCapitalCallThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a lenient capital call threshold score falls in. */
    public static String classifyLenientCapitalCallThreshold(double score) {
        if (score < 31.3) {
            return "critical";
        }
        if (score < 33.8) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 57546.0, in order. */
    public static int lenientCapitalCallThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57546.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double lenientCapitalCallThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
