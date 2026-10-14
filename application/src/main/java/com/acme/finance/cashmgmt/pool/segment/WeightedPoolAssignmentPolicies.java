package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedPoolAssignmentPolicies {
    private WeightedPoolAssignmentPolicies() {}

    public static double weightedPoolAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPoolAssignment() {
        Policy policy = Retries.defaultPolicy("weighted-pool-assignment");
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
