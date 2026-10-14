package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PoolPlanPolicies {
    private PoolPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolPlan() {
        Policy policy = Retries.defaultPolicy("pool-plan");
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

    /** Names the band a pool plan score falls in. */
    public static String classifyPoolPlan(double score) {
        if (score < 42.7) {
            return "watch";
        }
        if (score < 87.6) {
            return "critical";
        }
        if (score < 91.8) {
            return "elevated";
        }
        return "minimal";
    }
}
