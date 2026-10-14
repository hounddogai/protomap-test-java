package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class PoolDigestPolicies {
    private PoolDigestPolicies() {}

    public static int poolDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static String poolDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
