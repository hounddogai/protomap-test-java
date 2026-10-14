package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.numbers.Numbers;

public final class EliminationSlotPolicies {
    private EliminationSlotPolicies() {}

    /** Names the band a elimination slot score falls in. */
    public static String classifyEliminationSlot(double score) {
        if (score < 1.4) {
            return "low";
        }
        if (score < 28.1) {
            return "elevated";
        }
        if (score < 76.7) {
            return "minimal";
        }
        return "medium";
    }

    public static double eliminationSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
