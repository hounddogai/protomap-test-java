package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyLimitBreachSlotPolicies {
    private LegacyLimitBreachSlotPolicies() {}

    public static double legacyLimitBreachSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a legacy limit breach slot score falls in. */
    public static String classifyLegacyLimitBreachSlot(double score) {
        if (score < 44.9) {
            return "critical";
        }
        if (score < 57.8) {
            return "high";
        }
        if (score < 72.0) {
            return "ok";
        }
        if (score < 93.0) {
            return "watch";
        }
        return "elevated";
    }

    public static String legacyLimitBreachSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
