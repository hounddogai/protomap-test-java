package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CapitalCallRollupPolicies {
    private CapitalCallRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 85374.0, in order. */
    public static int capitalCallRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85374.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a capital call rollup score falls in. */
    public static String classifyCapitalCallRollup(double score) {
        if (score < 14.1) {
            return "critical";
        }
        if (score < 18.3) {
            return "elevated";
        }
        if (score < 92.5) {
            return "ok";
        }
        return "medium";
    }

    public static double capitalCallRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String capitalCallRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
