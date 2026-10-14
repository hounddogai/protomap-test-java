package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryPaymentScheduleRollupPolicies {
    private PrimaryPaymentScheduleRollupPolicies() {}

    public static int primaryPaymentScheduleRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double primaryPaymentScheduleRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
