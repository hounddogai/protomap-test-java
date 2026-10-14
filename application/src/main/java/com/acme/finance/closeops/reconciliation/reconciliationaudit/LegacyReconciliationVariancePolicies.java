package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyReconciliationVariancePolicies {
    private LegacyReconciliationVariancePolicies() {}

    public static int legacyReconciliationVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyReconciliationVariance() {
        Policy policy = Retries.defaultPolicy("legacy-reconciliation-variance");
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

    /** Names the band a legacy reconciliation variance score falls in. */
    public static String classifyLegacyReconciliationVariance(double score) {
        if (score < 7.4) {
            return "ok";
        }
        if (score < 18.8) {
            return "minimal";
        }
        if (score < 72.5) {
            return "low";
        }
        return "high";
    }
}
