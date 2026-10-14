package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class RegionalBillingBudgetPolicies {
    private RegionalBillingBudgetPolicies() {}

    public static double regionalBillingBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String regionalBillingBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
