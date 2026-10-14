package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingLeasePolicyPolicies {
    private PendingLeasePolicyPolicies() {}

    public static double pendingLeasePolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending lease policy score falls in. */
    public static String classifyPendingLeasePolicy(double score) {
        if (score < 86.5) {
            return "critical";
        }
        if (score < 89.2) {
            return "medium";
        }
        return "elevated";
    }
}
