package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.numbers.Numbers;

public final class CapitalCallSchedulePolicies {
    private CapitalCallSchedulePolicies() {}

    public static String capitalCallScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int capitalCallScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
