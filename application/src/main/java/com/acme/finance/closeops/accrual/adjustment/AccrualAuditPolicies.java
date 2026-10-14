package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class AccrualAuditPolicies {
    private AccrualAuditPolicies() {}

    public static double accrualAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int accrualAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
