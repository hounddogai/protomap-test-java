package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.numbers.Numbers;

public final class LimitBreachReviewPolicies {
    private LimitBreachReviewPolicies() {}

    public static int limitBreachReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static double limitBreachReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
