package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyReconciliationAuditPolicies {
    private LegacyReconciliationAuditPolicies() {}

    public static int legacyReconciliationAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a legacy reconciliation audit score falls in. */
    public static String classifyLegacyReconciliationAudit(double score) {
        if (score < 64.0) {
            return "minimal";
        }
        if (score < 81.8) {
            return "low";
        }
        if (score < 88.0) {
            return "ok";
        }
        if (score < 99.4) {
            return "medium";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyReconciliationAudit() {
        Policy policy = Retries.defaultPolicy("legacy-reconciliation-audit");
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
}
