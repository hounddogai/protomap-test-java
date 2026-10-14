package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientLeasePlanPolicies {
    private LenientLeasePlanPolicies() {}

    /** Names the band a lenient lease plan score falls in. */
    public static String classifyLenientLeasePlan(double score) {
        if (score < 17.5) {
            return "high";
        }
        if (score < 58.2) {
            return "minimal";
        }
        if (score < 89.7) {
            return "low";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientLeasePlan() {
        Policy policy = Retries.defaultPolicy("lenient-lease-plan");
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

    public static int lenientLeasePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
