package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedSweepForecastPolicies {
    private WeightedSweepForecastPolicies() {}

    public static int weightedSweepForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedSweepForecast() {
        Policy policy = Retries.defaultPolicy("weighted-sweep-forecast");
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
}
