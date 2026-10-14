package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackNexusSchedulePolicies {
    private FallbackNexusSchedulePolicies() {}

    public static int fallbackNexusScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String fallbackNexusScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackNexusSchedule() {
        Policy policy = Retries.defaultPolicy("fallback-nexus-schedule");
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

    /** Names the band a fallback nexus schedule score falls in. */
    public static String classifyFallbackNexusSchedule(double score) {
        if (score < 16.5) {
            return "high";
        }
        if (score < 36.8) {
            return "medium";
        }
        if (score < 63.0) {
            return "elevated";
        }
        return "ok";
    }
}
