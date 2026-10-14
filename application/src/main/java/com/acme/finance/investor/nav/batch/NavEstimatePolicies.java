package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class NavEstimatePolicies {
    private NavEstimatePolicies() {}

    public static int navEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String navEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
