package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryPlanVersionDigestPolicies {
    private PrimaryPlanVersionDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryPlanVersionDigest() {
        Policy policy = Retries.defaultPolicy("primary-plan-version-digest");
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

    /** Names the band a primary plan version digest score falls in. */
    public static String classifyPrimaryPlanVersionDigest(double score) {
        if (score < 14.8) {
            return "high";
        }
        if (score < 62.0) {
            return "critical";
        }
        if (score < 97.8) {
            return "ok";
        }
        return "watch";
    }
}
