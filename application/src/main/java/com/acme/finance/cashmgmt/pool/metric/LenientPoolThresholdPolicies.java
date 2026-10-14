package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientPoolThresholdPolicies {
    private LenientPoolThresholdPolicies() {}

    /** Names the band a lenient pool threshold score falls in. */
    public static String classifyLenientPoolThreshold(double score) {
        if (score < 27.6) {
            return "ok";
        }
        if (score < 63.8) {
            return "high";
        }
        if (score < 68.5) {
            return "watch";
        }
        return "medium";
    }

    public static String lenientPoolThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
