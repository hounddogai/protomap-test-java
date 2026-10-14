package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class CashPositionScorePolicies {
    private CashPositionScorePolicies() {}

    public static double cashPositionScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.4;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int cashPositionScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
