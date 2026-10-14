package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveSweepPolicyPolicies {
    private AdaptiveSweepPolicyPolicies() {}

    /** Names the band a adaptive sweep policy score falls in. */
    public static String classifyAdaptiveSweepPolicy(double score) {
        if (score < 4.7) {
            return "critical";
        }
        if (score < 12.8) {
            return "medium";
        }
        if (score < 29.9) {
            return "minimal";
        }
        if (score < 50.9) {
            return "elevated";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveSweepPolicy() {
        Policy policy = Retries.defaultPolicy("adaptive-sweep-policy");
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
