package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalProfilePolicies {
    private RenewalProfilePolicies() {}

    public static String renewalProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double renewalProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a renewal profile score falls in. */
    public static String classifyRenewalProfile(double score) {
        if (score < 34.7) {
            return "critical";
        }
        if (score < 75.8) {
            return "low";
        }
        if (score < 95.5) {
            return "high";
        }
        return "watch";
    }
}
