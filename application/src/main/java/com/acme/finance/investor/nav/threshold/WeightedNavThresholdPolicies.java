package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedNavThresholdPolicies {
    private WeightedNavThresholdPolicies() {}

    public static int weightedNavThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String weightedNavThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
