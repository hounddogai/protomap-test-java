package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingTierPolicies {
    private FilingTierPolicies() {}

    public static double filingTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String filingTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
