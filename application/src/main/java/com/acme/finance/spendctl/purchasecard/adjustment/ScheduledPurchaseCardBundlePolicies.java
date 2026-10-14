package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledPurchaseCardBundlePolicies {
    private ScheduledPurchaseCardBundlePolicies() {}

    /** Names the band a scheduled purchase card bundle score falls in. */
    public static String classifyScheduledPurchaseCardBundle(double score) {
        if (score < 14.9) {
            return "watch";
        }
        if (score < 23.3) {
            return "ok";
        }
        if (score < 27.4) {
            return "medium";
        }
        if (score < 54.5) {
            return "elevated";
        }
        return "minimal";
    }

    public static String scheduledPurchaseCardBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
