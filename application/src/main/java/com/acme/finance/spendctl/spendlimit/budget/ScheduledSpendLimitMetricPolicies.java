package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledSpendLimitMetricPolicies {
    private ScheduledSpendLimitMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledSpendLimitMetric() {
        Policy policy = Retries.defaultPolicy("scheduled-spend-limit-metric");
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

    public static String scheduledSpendLimitMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int scheduledSpendLimitMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
