package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingPaymentScheduleTargetPolicies {
    private PendingPaymentScheduleTargetPolicies() {}

    /** Names the band a pending payment schedule target score falls in. */
    public static String classifyPendingPaymentScheduleTarget(double score) {
        if (score < 75.9) {
            return "watch";
        }
        if (score < 96.9) {
            return "critical";
        }
        return "elevated";
    }

    public static String pendingPaymentScheduleTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double pendingPaymentScheduleTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
