package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedRemeasurementLedgerPolicies {
    private WeightedRemeasurementLedgerPolicies() {}

    public static String weightedRemeasurementLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int weightedRemeasurementLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
