package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledBillingCheckpointPolicies {
    private ScheduledBillingCheckpointPolicies() {}

    public static double scheduledBillingCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a scheduled billing checkpoint score falls in. */
    public static String classifyScheduledBillingCheckpoint(double score) {
        if (score < 7.7) {
            return "ok";
        }
        if (score < 23.3) {
            return "minimal";
        }
        if (score < 47.5) {
            return "elevated";
        }
        if (score < 62.8) {
            return "low";
        }
        return "critical";
    }
}
