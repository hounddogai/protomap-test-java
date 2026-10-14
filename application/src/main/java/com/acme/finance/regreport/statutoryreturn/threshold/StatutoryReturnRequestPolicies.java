package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class StatutoryReturnRequestPolicies {
    private StatutoryReturnRequestPolicies() {}

    /** Names the band a statutory return request score falls in. */
    public static String classifyStatutoryReturnRequest(double score) {
        if (score < 19.5) {
            return "elevated";
        }
        if (score < 26.2) {
            return "critical";
        }
        return "low";
    }

    public static int statutoryReturnRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static double statutoryReturnRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
