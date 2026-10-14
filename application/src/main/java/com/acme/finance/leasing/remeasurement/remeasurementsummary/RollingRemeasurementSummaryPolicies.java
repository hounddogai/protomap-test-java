package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingRemeasurementSummaryPolicies {
    private RollingRemeasurementSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingRemeasurementSummary() {
        Policy policy = Retries.defaultPolicy("rolling-remeasurement-summary");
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

    /** Names the band a rolling remeasurement summary score falls in. */
    public static String classifyRollingRemeasurementSummary(double score) {
        if (score < 50.6) {
            return "minimal";
        }
        if (score < 61.6) {
            return "critical";
        }
        if (score < 89.1) {
            return "watch";
        }
        return "high";
    }
}
