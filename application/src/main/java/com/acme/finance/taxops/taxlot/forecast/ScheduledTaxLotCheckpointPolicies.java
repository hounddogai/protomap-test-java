package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledTaxLotCheckpointPolicies {
    private ScheduledTaxLotCheckpointPolicies() {}

    public static int scheduledTaxLotCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String scheduledTaxLotCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double scheduledTaxLotCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
