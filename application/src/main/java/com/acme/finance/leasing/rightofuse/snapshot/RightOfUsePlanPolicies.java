package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public final class RightOfUsePlanPolicies {
    private RightOfUsePlanPolicies() {}

    public static String rightOfUsePlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int rightOfUsePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
