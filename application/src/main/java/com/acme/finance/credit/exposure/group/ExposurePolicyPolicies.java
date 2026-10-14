package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ExposurePolicyPolicies {
    private ExposurePolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposurePolicy() {
        Policy policy = Retries.defaultPolicy("exposure-policy");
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

    public static int exposurePolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
