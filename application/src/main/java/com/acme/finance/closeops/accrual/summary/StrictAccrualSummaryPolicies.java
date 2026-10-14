package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.numbers.Numbers;

public final class StrictAccrualSummaryPolicies {
    private StrictAccrualSummaryPolicies() {}

    public static double strictAccrualSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int strictAccrualSummarySpan(int start, int end) {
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
