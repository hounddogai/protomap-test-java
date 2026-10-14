package com.acme.finance.credit.rating.threshold;

import java.util.List;

public final class RatingThresholdPolicies {
    private RatingThresholdPolicies() {}

    public static int ratingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 17679.0, in order. */
    public static int ratingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17679.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
