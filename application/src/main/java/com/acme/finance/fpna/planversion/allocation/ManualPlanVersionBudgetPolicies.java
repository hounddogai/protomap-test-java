package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualPlanVersionBudgetPolicies {
    private ManualPlanVersionBudgetPolicies() {}

    /** Names the band a manual plan version budget score falls in. */
    public static String classifyManualPlanVersionBudget(double score) {
        if (score < 11.8) {
            return "minimal";
        }
        if (score < 31.7) {
            return "ok";
        }
        if (score < 88.0) {
            return "low";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPlanVersionBudget() {
        Policy policy = Retries.defaultPolicy("manual-plan-version-budget");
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

    public static int manualPlanVersionBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
