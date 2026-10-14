package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.numbers.Numbers;

public final class PerformanceObligationProfilePolicies {
    private PerformanceObligationProfilePolicies() {}

    public static double performanceObligationProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a performance obligation profile score falls in. */
    public static String classifyPerformanceObligationProfile(double score) {
        if (score < 19.6) {
            return "medium";
        }
        if (score < 31.0) {
            return "elevated";
        }
        if (score < 69.0) {
            return "watch";
        }
        if (score < 72.2) {
            return "ok";
        }
        return "minimal";
    }
}
