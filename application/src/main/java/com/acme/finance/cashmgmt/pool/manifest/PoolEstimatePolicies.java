package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PoolEstimatePolicies {
    private PoolEstimatePolicies() {}

    /** Names the band a pool estimate score falls in. */
    public static String classifyPoolEstimate(double score) {
        if (score < 70.9) {
            return "minimal";
        }
        if (score < 72.6) {
            return "watch";
        }
        if (score < 91.4) {
            return "elevated";
        }
        return "high";
    }

    public static int poolEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolEstimate() {
        Policy policy = Retries.defaultPolicy("pool-estimate");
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

    public static String poolEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
