package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class PurchaseCardDraftPolicies {
    private PurchaseCardDraftPolicies() {}

    public static double purchaseCardDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a purchase card draft score falls in. */
    public static String classifyPurchaseCardDraft(double score) {
        if (score < 26.7) {
            return "minimal";
        }
        if (score < 57.5) {
            return "watch";
        }
        if (score < 90.5) {
            return "high";
        }
        return "medium";
    }
}
