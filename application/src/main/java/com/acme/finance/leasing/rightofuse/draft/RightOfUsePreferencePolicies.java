package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RightOfUsePreferencePolicies {
    private RightOfUsePreferencePolicies() {}

    /** Names the band a right of use preference score falls in. */
    public static String classifyRightOfUsePreference(double score) {
        if (score < 5.2) {
            return "ok";
        }
        if (score < 10.7) {
            return "medium";
        }
        if (score < 24.6) {
            return "low";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRightOfUsePreference() {
        Policy policy = Retries.defaultPolicy("right-of-use-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
