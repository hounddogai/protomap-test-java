package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalRulePolicies {
    private RenewalRulePolicies() {}

    public static int renewalRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static double renewalRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
