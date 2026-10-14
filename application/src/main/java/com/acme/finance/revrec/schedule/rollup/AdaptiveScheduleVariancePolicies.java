package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveScheduleVariancePolicies {
    private AdaptiveScheduleVariancePolicies() {}

    public static String adaptiveScheduleVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveScheduleVariance() {
        Policy policy = Retries.defaultPolicy("adaptive-schedule-variance");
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
