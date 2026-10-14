package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class DeferralThresholdPolicies {
    private DeferralThresholdPolicies() {}

    public static double deferralThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String deferralThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
