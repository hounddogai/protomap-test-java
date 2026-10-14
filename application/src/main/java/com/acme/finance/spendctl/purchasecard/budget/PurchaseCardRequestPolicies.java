package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class PurchaseCardRequestPolicies {
    private PurchaseCardRequestPolicies() {}

    public static int purchaseCardRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double purchaseCardRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
