package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalDeferralSummaryPolicies {
    private GlobalDeferralSummaryPolicies() {}

    public static int globalDeferralSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a global deferral summary score falls in. */
    public static String classifyGlobalDeferralSummary(double score) {
        if (score < 11.5) {
            return "critical";
        }
        if (score < 31.0) {
            return "elevated";
        }
        if (score < 69.0) {
            return "watch";
        }
        return "low";
    }

    public static double globalDeferralSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
