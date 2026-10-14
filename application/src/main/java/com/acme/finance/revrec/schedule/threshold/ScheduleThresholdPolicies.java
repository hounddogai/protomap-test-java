package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduleThresholdPolicies {
    private ScheduleThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleThreshold() {
        Policy policy = Retries.defaultPolicy("schedule-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a schedule threshold score falls in. */
    public static String classifyScheduleThreshold(double score) {
        if (score < 16.4) {
            return "elevated";
        }
        if (score < 26.6) {
            return "minimal";
        }
        return "high";
    }

    public static double scheduleThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
