package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PoolTierPolicies {
    private PoolTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolTier() {
        Policy policy = Retries.defaultPolicy("pool-tier");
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

    /** Names the band a pool tier score falls in. */
    public static String classifyPoolTier(double score) {
        if (score < 14.1) {
            return "low";
        }
        if (score < 56.0) {
            return "critical";
        }
        if (score < 66.7) {
            return "watch";
        }
        if (score < 91.2) {
            return "elevated";
        }
        return "high";
    }
}
