package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PeriodCloseBundlePolicies {
    private PeriodCloseBundlePolicies() {}

    public static int periodCloseBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseBundle() {
        Policy policy = Retries.defaultPolicy("period-close-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
