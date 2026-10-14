package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalNavThresholdPolicies {
    private GlobalNavThresholdPolicies() {}

    public static double globalNavThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String globalNavThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
