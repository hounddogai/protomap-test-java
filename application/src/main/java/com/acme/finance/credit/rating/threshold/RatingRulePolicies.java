package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class RatingRulePolicies {
    private RatingRulePolicies() {}

    public static double ratingRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String ratingRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
