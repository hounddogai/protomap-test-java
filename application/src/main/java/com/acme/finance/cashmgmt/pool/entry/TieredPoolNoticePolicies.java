package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TieredPoolNoticePolicies {
    private TieredPoolNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPoolNotice() {
        Policy policy = Retries.defaultPolicy("tiered-pool-notice");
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

    public static int tieredPoolNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String tieredPoolNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double tieredPoolNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
