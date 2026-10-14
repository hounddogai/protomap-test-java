package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public final class ProvisionSummaryPolicies {
    private ProvisionSummaryPolicies() {}

    public static double provisionSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a provision summary score falls in. */
    public static String classifyProvisionSummary(double score) {
        if (score < 55.5) {
            return "critical";
        }
        if (score < 84.8) {
            return "high";
        }
        if (score < 85.3) {
            return "medium";
        }
        return "elevated";
    }
}
