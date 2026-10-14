package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingNexusRequestPolicies {
    private RollingNexusRequestPolicies() {}

    /** Names the band a rolling nexus request score falls in. */
    public static String classifyRollingNexusRequest(double score) {
        if (score < 1.1) {
            return "medium";
        }
        if (score < 28.9) {
            return "minimal";
        }
        if (score < 41.5) {
            return "elevated";
        }
        if (score < 92.8) {
            return "critical";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingNexusRequest() {
        Policy policy = Retries.defaultPolicy("rolling-nexus-request");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
