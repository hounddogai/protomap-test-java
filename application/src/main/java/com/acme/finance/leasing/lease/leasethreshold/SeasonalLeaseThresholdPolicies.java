package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalLeaseThresholdPolicies {
    private SeasonalLeaseThresholdPolicies() {}

    public static double seasonalLeaseThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String seasonalLeaseThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
