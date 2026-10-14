package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.numbers.Numbers;

public final class TaxReturnManifestPolicies {
    private TaxReturnManifestPolicies() {}

    public static double taxReturnManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int taxReturnManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String taxReturnManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
