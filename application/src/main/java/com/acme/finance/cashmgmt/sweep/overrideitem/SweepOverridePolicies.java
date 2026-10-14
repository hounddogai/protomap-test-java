package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class SweepOverridePolicies {
    private SweepOverridePolicies() {}

    public static int sweepOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String sweepOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
