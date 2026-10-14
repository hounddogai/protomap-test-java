package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryHeadcountPlanCheckpointPolicies {
    private PrimaryHeadcountPlanCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryHeadcountPlanCheckpoint() {
        Policy policy = Retries.defaultPolicy("primary-headcount-plan-checkpoint");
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

    /** Names the band a primary headcount plan checkpoint score falls in. */
    public static String classifyPrimaryHeadcountPlanCheckpoint(double score) {
        if (score < 31.0) {
            return "elevated";
        }
        if (score < 87.2) {
            return "ok";
        }
        return "watch";
    }
}
