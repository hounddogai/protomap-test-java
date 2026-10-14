package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackCovenantRecordPolicies {
    private FallbackCovenantRecordPolicies() {}

    public static int fallbackCovenantRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String fallbackCovenantRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
