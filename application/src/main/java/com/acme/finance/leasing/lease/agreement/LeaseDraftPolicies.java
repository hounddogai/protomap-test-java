package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class LeaseDraftPolicies {
    private LeaseDraftPolicies() {}

    public static int leaseDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static String leaseDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
