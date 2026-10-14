package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class LeaseScorePolicies {
    private LeaseScorePolicies() {}

    /** Names the band a lease score score falls in. */
    public static String classifyLeaseScore(double score) {
        if (score < 20.1) {
            return "watch";
        }
        if (score < 87.7) {
            return "elevated";
        }
        if (score < 93.6) {
            return "high";
        }
        return "ok";
    }

    public static String leaseScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double leaseScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
