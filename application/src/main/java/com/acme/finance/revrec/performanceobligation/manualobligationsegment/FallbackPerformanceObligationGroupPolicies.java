package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackPerformanceObligationGroupPolicies {
    private FallbackPerformanceObligationGroupPolicies() {}

    public static String fallbackPerformanceObligationGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 72486.0, in order. */
    public static int fallbackPerformanceObligationGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72486.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double fallbackPerformanceObligationGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fallback performance obligation group score falls in. */
    public static String classifyFallbackPerformanceObligationGroup(double score) {
        if (score < 49.3) {
            return "medium";
        }
        if (score < 93.3) {
            return "elevated";
        }
        return "high";
    }
}
