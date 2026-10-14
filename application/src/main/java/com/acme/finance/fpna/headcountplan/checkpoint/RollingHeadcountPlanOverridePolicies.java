package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingHeadcountPlanOverridePolicies {
    private RollingHeadcountPlanOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingHeadcountPlanOverride() {
        Policy policy = Retries.defaultPolicy("rolling-headcount-plan-override");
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

    public static int rollingHeadcountPlanOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
