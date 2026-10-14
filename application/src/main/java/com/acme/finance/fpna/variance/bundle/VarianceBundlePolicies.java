package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class VarianceBundlePolicies {
    private VarianceBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceBundle() {
        Policy policy = Retries.defaultPolicy("variance-bundle");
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

    public static int varianceBundleSpan(int start, int end) {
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
