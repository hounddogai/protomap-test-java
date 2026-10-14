package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultPerformanceObligationExceptionPolicies {
    private DefaultPerformanceObligationExceptionPolicies() {}

    public static double defaultPerformanceObligationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int defaultPerformanceObligationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
