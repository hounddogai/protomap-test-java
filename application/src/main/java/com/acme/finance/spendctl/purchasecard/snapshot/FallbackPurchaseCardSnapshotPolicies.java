package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackPurchaseCardSnapshotPolicies {
    private FallbackPurchaseCardSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPurchaseCardSnapshot() {
        Policy policy = Retries.defaultPolicy("fallback-purchase-card-snapshot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a fallback purchase card snapshot score falls in. */
    public static String classifyFallbackPurchaseCardSnapshot(double score) {
        if (score < 14.0) {
            return "high";
        }
        if (score < 28.4) {
            return "medium";
        }
        if (score < 53.5) {
            return "ok";
        }
        if (score < 92.1) {
            return "critical";
        }
        return "elevated";
    }
}
