package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientCashPositionPlanPolicies {
    private LenientCashPositionPlanPolicies() {}

    /** Names the band a lenient cash position plan score falls in. */
    public static String classifyLenientCashPositionPlan(double score) {
        if (score < 21.9) {
            return "ok";
        }
        if (score < 29.2) {
            return "high";
        }
        if (score < 87.0) {
            return "low";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientCashPositionPlan() {
        Policy policy = Retries.defaultPolicy("lenient-cash-position-plan");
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
