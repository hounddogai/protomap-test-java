package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveDeferralEstimatePolicies {
    private AdaptiveDeferralEstimatePolicies() {}

    /** Names the band a adaptive deferral estimate score falls in. */
    public static String classifyAdaptiveDeferralEstimate(double score) {
        if (score < 8.6) {
            return "ok";
        }
        if (score < 52.2) {
            return "low";
        }
        return "critical";
    }

    public static double adaptiveDeferralEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
