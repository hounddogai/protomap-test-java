package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class CollateralReviewPolicies {
    private CollateralReviewPolicies() {}

    public static double collateralReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int collateralReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
