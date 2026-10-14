package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class CapitalCallBudgetPolicies {
    private CapitalCallBudgetPolicies() {}

    public static double capitalCallBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int capitalCallBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
