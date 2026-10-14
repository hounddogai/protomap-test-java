package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.numbers.Numbers;

public final class PurchaseCardDigestPolicies {
    private PurchaseCardDigestPolicies() {}

    /** Names the band a purchase card digest score falls in. */
    public static String classifyPurchaseCardDigest(double score) {
        if (score < 36.6) {
            return "elevated";
        }
        if (score < 42.0) {
            return "low";
        }
        if (score < 58.9) {
            return "medium";
        }
        return "high";
    }

    public static double purchaseCardDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String purchaseCardDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
