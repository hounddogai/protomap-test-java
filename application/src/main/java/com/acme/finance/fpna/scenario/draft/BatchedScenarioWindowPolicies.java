package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BatchedScenarioWindowPolicies {
    private BatchedScenarioWindowPolicies() {}

    /** Names the band a batched scenario window score falls in. */
    public static String classifyBatchedScenarioWindow(double score) {
        if (score < 19.5) {
            return "low";
        }
        if (score < 88.4) {
            return "high";
        }
        return "minimal";
    }

    public static int batchedScenarioWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedScenarioWindow() {
        Policy policy = Retries.defaultPolicy("batched-scenario-window");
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
}
