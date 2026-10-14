package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackPlanVersionVariancePolicies {
    private FallbackPlanVersionVariancePolicies() {}

    public static double fallbackPlanVersionVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPlanVersionVariance() {
        Policy policy = Retries.defaultPolicy("fallback-plan-version-variance");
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
}
