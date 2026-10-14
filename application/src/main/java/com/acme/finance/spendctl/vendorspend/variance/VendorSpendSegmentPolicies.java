package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.numbers.Numbers;

public final class VendorSpendSegmentPolicies {
    private VendorSpendSegmentPolicies() {}

    public static String vendorSpendSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int vendorSpendSegmentSpan(int start, int end) {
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
