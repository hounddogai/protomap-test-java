package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedEliminationVariancePolicies {
    private WeightedEliminationVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedEliminationVariance() {
        Policy policy = Retries.defaultPolicy("weighted-elimination-variance");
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

    public static int weightedEliminationVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
