package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackPoolPolicyPolicies {
    private FallbackPoolPolicyPolicies() {}

    public static int fallbackPoolPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPoolPolicy() {
        Policy policy = Retries.defaultPolicy("fallback-pool-policy");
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
}
