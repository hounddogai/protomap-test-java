package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictDistributionSummaryPolicies {
    private StrictDistributionSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictDistributionSummary() {
        Policy policy = Retries.defaultPolicy("strict-distribution-summary");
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

    public static int strictDistributionSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
