package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class RemeasurementPolicyPolicies {
    private RemeasurementPolicyPolicies() {}

    public static String remeasurementPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int remeasurementPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double remeasurementPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
