package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalDistributionProfilePolicies {
    private GlobalDistributionProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalDistributionProfile() {
        Policy policy = Retries.defaultPolicy("global-distribution-profile");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int globalDistributionProfileSpan(int start, int end) {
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
