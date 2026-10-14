package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredCapitalCallDigestPolicies {
    private TieredCapitalCallDigestPolicies() {}

    /** Names the band a tiered capital call digest score falls in. */
    public static String classifyTieredCapitalCallDigest(double score) {
        if (score < 53.0) {
            return "low";
        }
        if (score < 65.5) {
            return "minimal";
        }
        if (score < 72.2) {
            return "high";
        }
        if (score < 86.7) {
            return "medium";
        }
        return "watch";
    }

    public static String tieredCapitalCallDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
