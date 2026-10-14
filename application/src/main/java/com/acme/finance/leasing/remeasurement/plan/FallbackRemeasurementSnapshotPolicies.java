package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackRemeasurementSnapshotPolicies {
    private FallbackRemeasurementSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackRemeasurementSnapshot() {
        Policy policy = Retries.defaultPolicy("fallback-remeasurement-snapshot");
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

    /** Names the band a fallback remeasurement snapshot score falls in. */
    public static String classifyFallbackRemeasurementSnapshot(double score) {
        if (score < 17.4) {
            return "medium";
        }
        if (score < 25.0) {
            return "critical";
        }
        if (score < 63.1) {
            return "ok";
        }
        if (score < 83.4) {
            return "watch";
        }
        return "high";
    }
}
