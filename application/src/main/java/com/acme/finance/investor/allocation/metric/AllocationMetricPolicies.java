package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class AllocationMetricPolicies {
    private AllocationMetricPolicies() {}

    public static int allocationMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double allocationMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
