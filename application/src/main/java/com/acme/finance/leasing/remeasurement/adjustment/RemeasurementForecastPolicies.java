package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RemeasurementForecastPolicies {
    private RemeasurementForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementForecast() {
        Policy policy = Retries.defaultPolicy("remeasurement-forecast");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a remeasurement forecast score falls in. */
    public static String classifyRemeasurementForecast(double score) {
        if (score < 2.7) {
            return "elevated";
        }
        if (score < 11.2) {
            return "watch";
        }
        if (score < 73.5) {
            return "minimal";
        }
        if (score < 86.1) {
            return "medium";
        }
        return "high";
    }

    public static double remeasurementForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
