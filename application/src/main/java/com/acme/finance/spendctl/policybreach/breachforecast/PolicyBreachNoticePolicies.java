package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public final class PolicyBreachNoticePolicies {
    private PolicyBreachNoticePolicies() {}

    public static double policyBreachNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int policyBreachNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
