package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class AmortizationDraftPolicies {
    private AmortizationDraftPolicies() {}

    public static double amortizationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int amortizationDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
