package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.numbers.Numbers;

public final class LeaseCyclePolicies {
    private LeaseCyclePolicies() {}

    public static String leaseCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double leaseCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lease cycle score falls in. */
    public static String classifyLeaseCycle(double score) {
        if (score < 55.0) {
            return "medium";
        }
        if (score < 89.6) {
            return "high";
        }
        if (score < 90.6) {
            return "ok";
        }
        return "minimal";
    }
}
