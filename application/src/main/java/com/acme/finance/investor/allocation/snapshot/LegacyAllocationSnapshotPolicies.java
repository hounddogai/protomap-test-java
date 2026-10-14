package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyAllocationSnapshotPolicies {
    private LegacyAllocationSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyAllocationSnapshot() {
        Policy policy = Retries.defaultPolicy("legacy-allocation-snapshot");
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

    /** Names the band a legacy allocation snapshot score falls in. */
    public static String classifyLegacyAllocationSnapshot(double score) {
        if (score < 32.0) {
            return "medium";
        }
        if (score < 37.1) {
            return "ok";
        }
        return "critical";
    }

    public static double legacyAllocationSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
