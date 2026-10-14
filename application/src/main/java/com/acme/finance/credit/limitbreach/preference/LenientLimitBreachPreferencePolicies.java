package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientLimitBreachPreferencePolicies {
    private LenientLimitBreachPreferencePolicies() {}

    public static double lenientLimitBreachPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String lenientLimitBreachPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a lenient limit breach preference score falls in. */
    public static String classifyLenientLimitBreachPreference(double score) {
        if (score < 35.5) {
            return "medium";
        }
        if (score < 63.4) {
            return "elevated";
        }
        if (score < 74.6) {
            return "low";
        }
        if (score < 78.9) {
            return "ok";
        }
        return "critical";
    }
}
