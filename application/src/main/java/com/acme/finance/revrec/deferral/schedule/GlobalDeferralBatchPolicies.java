package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalDeferralBatchPolicies {
    private GlobalDeferralBatchPolicies() {}

    public static double globalDeferralBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.02;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String globalDeferralBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int globalDeferralBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
