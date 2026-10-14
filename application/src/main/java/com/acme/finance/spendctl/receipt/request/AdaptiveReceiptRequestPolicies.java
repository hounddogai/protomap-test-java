package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveReceiptRequestPolicies {
    private AdaptiveReceiptRequestPolicies() {}

    /** Names the band a adaptive receipt request score falls in. */
    public static String classifyAdaptiveReceiptRequest(double score) {
        if (score < 12.8) {
            return "low";
        }
        if (score < 42.5) {
            return "minimal";
        }
        if (score < 56.7) {
            return "medium";
        }
        if (score < 70.4) {
            return "elevated";
        }
        return "ok";
    }

    public static String adaptiveReceiptRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
