package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PlanVersionForecastPolicies {
    private PlanVersionForecastPolicies() {}

    public static int planVersionForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionForecast() {
        Policy policy = Retries.defaultPolicy("plan-version-forecast");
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
}
