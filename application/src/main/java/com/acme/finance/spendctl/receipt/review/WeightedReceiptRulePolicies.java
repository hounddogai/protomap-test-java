package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedReceiptRulePolicies {
    private WeightedReceiptRulePolicies() {}

    public static int weightedReceiptRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static double weightedReceiptRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
