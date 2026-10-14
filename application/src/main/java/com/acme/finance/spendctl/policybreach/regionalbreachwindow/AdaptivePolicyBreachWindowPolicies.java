package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptivePolicyBreachWindowPolicies {
    private AdaptivePolicyBreachWindowPolicies() {}

    /** Names the band a adaptive policy breach window score falls in. */
    public static String classifyAdaptivePolicyBreachWindow(double score) {
        if (score < 16.9) {
            return "watch";
        }
        if (score < 38.3) {
            return "critical";
        }
        if (score < 76.3) {
            return "ok";
        }
        return "minimal";
    }

    public static double adaptivePolicyBreachWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
