package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class PeriodCloseBudgetPolicies {
    private PeriodCloseBudgetPolicies() {}

    public static int periodCloseBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double periodCloseBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a period close budget score falls in. */
    public static String classifyPeriodCloseBudget(double score) {
        if (score < 30.8) {
            return "watch";
        }
        if (score < 51.4) {
            return "minimal";
        }
        return "critical";
    }

    public static String periodCloseBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
