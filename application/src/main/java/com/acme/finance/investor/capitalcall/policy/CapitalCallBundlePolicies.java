package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class CapitalCallBundlePolicies {
    private CapitalCallBundlePolicies() {}

    /** Names the band a capital call bundle score falls in. */
    public static String classifyCapitalCallBundle(double score) {
        if (score < 7.3) {
            return "low";
        }
        if (score < 39.7) {
            return "watch";
        }
        if (score < 90.6) {
            return "critical";
        }
        return "minimal";
    }

    public static String capitalCallBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
