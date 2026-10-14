package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public final class DeferralMappingPolicies {
    private DeferralMappingPolicies() {}

    public static double deferralMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String deferralMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
