package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class LimitBreachAuditPolicies {
    private LimitBreachAuditPolicies() {}

    public static int limitBreachAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static double limitBreachAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
