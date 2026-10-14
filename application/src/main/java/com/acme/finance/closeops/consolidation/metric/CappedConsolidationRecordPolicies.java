package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedConsolidationRecordPolicies {
    private CappedConsolidationRecordPolicies() {}

    public static int cappedConsolidationRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String cappedConsolidationRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double cappedConsolidationRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
