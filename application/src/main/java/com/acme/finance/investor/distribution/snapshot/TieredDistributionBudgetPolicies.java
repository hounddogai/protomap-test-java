package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredDistributionBudgetPolicies {
    private TieredDistributionBudgetPolicies() {}

    public static int tieredDistributionBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static String tieredDistributionBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
