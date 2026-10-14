package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalPolicyPolicies {
    private RenewalPolicyPolicies() {}

    public static int renewalPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static double renewalPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
