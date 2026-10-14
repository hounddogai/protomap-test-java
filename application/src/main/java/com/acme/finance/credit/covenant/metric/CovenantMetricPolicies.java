package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CovenantMetricPolicies {
    private CovenantMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantMetric() {
        Policy policy = Retries.defaultPolicy("covenant-metric");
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

    public static int covenantMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
