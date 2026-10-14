package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BatchedNexusCyclePolicies {
    private BatchedNexusCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedNexusCycle() {
        Policy policy = Retries.defaultPolicy("batched-nexus-cycle");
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

    /** Names the band a batched nexus cycle score falls in. */
    public static String classifyBatchedNexusCycle(double score) {
        if (score < 19.0) {
            return "high";
        }
        if (score < 23.6) {
            return "minimal";
        }
        if (score < 38.4) {
            return "elevated";
        }
        if (score < 70.2) {
            return "low";
        }
        return "medium";
    }

    public static double batchedNexusCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
