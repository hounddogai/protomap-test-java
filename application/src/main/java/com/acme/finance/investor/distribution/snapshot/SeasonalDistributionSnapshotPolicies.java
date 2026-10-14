package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalDistributionSnapshotPolicies {
    private SeasonalDistributionSnapshotPolicies() {}

    /** Names the band a seasonal distribution snapshot score falls in. */
    public static String classifySeasonalDistributionSnapshot(double score) {
        if (score < 23.9) {
            return "ok";
        }
        if (score < 89.5) {
            return "high";
        }
        if (score < 98.6) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalDistributionSnapshot() {
        Policy policy = Retries.defaultPolicy("seasonal-distribution-snapshot");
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

    public static int seasonalDistributionSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
