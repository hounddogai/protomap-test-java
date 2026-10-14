package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class LeaseEstimatePolicies {
    private LeaseEstimatePolicies() {}

    public static double leaseEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lease estimate score falls in. */
    public static String classifyLeaseEstimate(double score) {
        if (score < 14.0) {
            return "low";
        }
        if (score < 16.5) {
            return "medium";
        }
        return "ok";
    }
}
