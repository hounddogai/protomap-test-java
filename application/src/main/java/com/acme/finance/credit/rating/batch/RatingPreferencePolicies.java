package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RatingPreferencePolicies {
    private RatingPreferencePolicies() {}

    public static String ratingPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double ratingPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int ratingPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 98124.0, in order. */
    public static int ratingPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98124.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
