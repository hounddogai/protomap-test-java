package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalFundVariancePolicies {
    private GlobalFundVariancePolicies() {}

    public static int globalFundVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalFundVariance() {
        Policy policy = Retries.defaultPolicy("global-fund-variance");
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
}
