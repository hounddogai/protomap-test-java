package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackRenewalPolicyPolicies {
    private FallbackRenewalPolicyPolicies() {}

    public static double fallbackRenewalPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fallback renewal policy score falls in. */
    public static String classifyFallbackRenewalPolicy(double score) {
        if (score < 5.4) {
            return "elevated";
        }
        if (score < 91.3) {
            return "critical";
        }
        return "minimal";
    }
}
