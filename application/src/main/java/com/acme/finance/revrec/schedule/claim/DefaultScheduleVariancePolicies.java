package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DefaultScheduleVariancePolicies {
    private DefaultScheduleVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultScheduleVariance() {
        Policy policy = Retries.defaultPolicy("default-schedule-variance");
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

    public static String defaultScheduleVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
