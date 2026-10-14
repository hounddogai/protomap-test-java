package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyScheduleThresholdPolicies {
    private LegacyScheduleThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyScheduleThreshold() {
        Policy policy = Retries.defaultPolicy("legacy-schedule-threshold");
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

    public static String legacyScheduleThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
