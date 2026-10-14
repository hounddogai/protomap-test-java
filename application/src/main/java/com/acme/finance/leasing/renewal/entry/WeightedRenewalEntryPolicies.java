package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedRenewalEntryPolicies {
    private WeightedRenewalEntryPolicies() {}

    public static String weightedRenewalEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedRenewalEntry() {
        Policy policy = Retries.defaultPolicy("weighted-renewal-entry");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a weighted renewal entry score falls in. */
    public static String classifyWeightedRenewalEntry(double score) {
        if (score < 5.0) {
            return "low";
        }
        if (score < 37.5) {
            return "ok";
        }
        return "minimal";
    }

    public static double weightedRenewalEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
