package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingEliminationSlotPolicies {
    private PendingEliminationSlotPolicies() {}

    public static double pendingEliminationSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending elimination slot score falls in. */
    public static String classifyPendingEliminationSlot(double score) {
        if (score < 42.3) {
            return "low";
        }
        if (score < 61.3) {
            return "medium";
        }
        if (score < 73.1) {
            return "minimal";
        }
        if (score < 91.7) {
            return "elevated";
        }
        return "high";
    }

    public static String pendingEliminationSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
