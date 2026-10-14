package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledFilingNoticePolicies {
    private ScheduledFilingNoticePolicies() {}

    public static String scheduledFilingNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double scheduledFilingNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int scheduledFilingNoticeSpan(int start, int end) {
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
