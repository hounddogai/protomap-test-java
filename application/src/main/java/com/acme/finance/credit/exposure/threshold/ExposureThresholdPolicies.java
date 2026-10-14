package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ExposureThresholdPolicies {
    private ExposureThresholdPolicies() {}

    public static double exposureThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureThreshold() {
        Policy policy = Retries.defaultPolicy("exposure-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a exposure threshold score falls in. */
    public static String classifyExposureThreshold(double score) {
        if (score < 61.4) {
            return "minimal";
        }
        if (score < 90.6) {
            return "watch";
        }
        return "critical";
    }

    public static String exposureThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
