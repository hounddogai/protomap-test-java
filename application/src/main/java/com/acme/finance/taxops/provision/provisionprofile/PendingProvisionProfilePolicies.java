package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingProvisionProfilePolicies {
    private PendingProvisionProfilePolicies() {}

    public static String pendingProvisionProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double pendingProvisionProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending provision profile score falls in. */
    public static String classifyPendingProvisionProfile(double score) {
        if (score < 16.0) {
            return "elevated";
        }
        if (score < 29.2) {
            return "medium";
        }
        if (score < 49.1) {
            return "low";
        }
        if (score < 55.1) {
            return "critical";
        }
        return "ok";
    }
}
