package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LegacyTaxReturnReviewPolicies {
    private LegacyTaxReturnReviewPolicies() {}

    public static int legacyTaxReturnReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a legacy tax return review score falls in. */
    public static String classifyLegacyTaxReturnReview(double score) {
        if (score < 73.9) {
            return "low";
        }
        if (score < 94.6) {
            return "critical";
        }
        if (score < 98.4) {
            return "medium";
        }
        return "elevated";
    }

    public static double legacyTaxReturnReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 80102.0, in order. */
    public static int legacyTaxReturnReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80102.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
