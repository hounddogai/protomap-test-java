package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictDriverPlanPolicies {
    private StrictDriverPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictDriverPlan() {
        Policy policy = Retries.defaultPolicy("strict-driver-plan");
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

    public static int strictDriverPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
