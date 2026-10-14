package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PoolRollupPolicies {
    private PoolRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolRollup() {
        Policy policy = Retries.defaultPolicy("pool-rollup");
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

    public static int poolRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
