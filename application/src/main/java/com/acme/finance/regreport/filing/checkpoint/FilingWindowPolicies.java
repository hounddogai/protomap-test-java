package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingWindowPolicies {
    private FilingWindowPolicies() {}

    public static double filingWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int filingWindowSpan(int start, int end) {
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
