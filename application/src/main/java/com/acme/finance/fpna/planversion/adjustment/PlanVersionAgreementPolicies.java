package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PlanVersionAgreementPolicies {
    private PlanVersionAgreementPolicies() {}

    /** Names the band a plan version agreement score falls in. */
    public static String classifyPlanVersionAgreement(double score) {
        if (score < 44.5) {
            return "watch";
        }
        if (score < 60.0) {
            return "medium";
        }
        if (score < 79.2) {
            return "low";
        }
        if (score < 84.9) {
            return "critical";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionAgreement() {
        Policy policy = Retries.defaultPolicy("plan-version-agreement");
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
