package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class NavEntryPolicies {
    private NavEntryPolicies() {}

    /** Names the band a nav entry score falls in. */
    public static String classifyNavEntry(double score) {
        if (score < 42.7) {
            return "critical";
        }
        if (score < 53.1) {
            return "high";
        }
        if (score < 82.3) {
            return "ok";
        }
        return "watch";
    }

    public static double navEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
