package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RatingBudgetPolicies {
    private RatingBudgetPolicies() {}

    public static String ratingBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double ratingBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 90606.0, in order. */
    public static int ratingBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90606.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int ratingBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
