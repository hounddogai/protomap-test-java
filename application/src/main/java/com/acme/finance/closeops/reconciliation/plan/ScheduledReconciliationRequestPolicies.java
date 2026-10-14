package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledReconciliationRequestPolicies {
    private ScheduledReconciliationRequestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledReconciliationRequest() {
        Policy policy = Retries.defaultPolicy("scheduled-reconciliation-request");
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

    /** Names the band a scheduled reconciliation request score falls in. */
    public static String classifyScheduledReconciliationRequest(double score) {
        if (score < 26.7) {
            return "watch";
        }
        if (score < 45.5) {
            return "low";
        }
        if (score < 48.4) {
            return "medium";
        }
        if (score < 88.7) {
            return "critical";
        }
        return "elevated";
    }
}
