package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledCollateralNoticePolicies {
    private ScheduledCollateralNoticePolicies() {}

    public static int scheduledCollateralNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static double scheduledCollateralNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
