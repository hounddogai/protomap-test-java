package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalPoolThresholdPolicies {
    private SeasonalPoolThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalPoolThreshold() {
        Policy policy = Retries.defaultPolicy("seasonal-pool-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double seasonalPoolThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String seasonalPoolThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a seasonal pool threshold score falls in. */
    public static String classifySeasonalPoolThreshold(double score) {
        if (score < 48.8) {
            return "critical";
        }
        if (score < 50.4) {
            return "medium";
        }
        return "high";
    }
}
