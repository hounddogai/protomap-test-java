package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientFilingWindowPolicies {
    private LenientFilingWindowPolicies() {}

    public static String lenientFilingWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double lenientFilingWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
