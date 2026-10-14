package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalPurchaseCardCheckpointPolicies {
    private SeasonalPurchaseCardCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalPurchaseCardCheckpoint() {
        Policy policy = Retries.defaultPolicy("seasonal-purchase-card-checkpoint");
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

    /** Names the band a seasonal purchase card checkpoint score falls in. */
    public static String classifySeasonalPurchaseCardCheckpoint(double score) {
        if (score < 42.8) {
            return "minimal";
        }
        if (score < 62.7) {
            return "high";
        }
        if (score < 84.1) {
            return "elevated";
        }
        return "low";
    }
}
