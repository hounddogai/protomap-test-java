package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledDeferralAdjustmentPolicies {
    private ScheduledDeferralAdjustmentPolicies() {}

    /** Names the band a scheduled deferral adjustment score falls in. */
    public static String classifyScheduledDeferralAdjustment(double score) {
        if (score < 27.6) {
            return "minimal";
        }
        if (score < 34.4) {
            return "medium";
        }
        if (score < 70.2) {
            return "elevated";
        }
        if (score < 84.1) {
            return "low";
        }
        return "ok";
    }

    public static double scheduledDeferralAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String scheduledDeferralAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
