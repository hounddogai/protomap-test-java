package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackVendorSpendSegmentPolicies {
    private FallbackVendorSpendSegmentPolicies() {}

    public static double fallbackVendorSpendSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int fallbackVendorSpendSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
