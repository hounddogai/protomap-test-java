package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingSweepForecastPolicies {
    private RollingSweepForecastPolicies() {}

    public static String rollingSweepForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a rolling sweep forecast score falls in. */
    public static String classifyRollingSweepForecast(double score) {
        if (score < 38.1) {
            return "watch";
        }
        if (score < 46.6) {
            return "high";
        }
        if (score < 93.9) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingSweepForecast() {
        Policy policy = Retries.defaultPolicy("rolling-sweep-forecast");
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
}
