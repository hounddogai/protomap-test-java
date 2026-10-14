package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BatchedPerformanceObligationTargetPolicies {
    private BatchedPerformanceObligationTargetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedPerformanceObligationTarget() {
        Policy policy = Retries.defaultPolicy("batched-performance-obligation-target");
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

    public static double batchedPerformanceObligationTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
