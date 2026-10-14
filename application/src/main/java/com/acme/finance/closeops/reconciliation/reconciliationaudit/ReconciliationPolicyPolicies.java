package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReconciliationPolicyPolicies {
    private ReconciliationPolicyPolicies() {}

    public static int reconciliationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationPolicy() {
        Policy policy = Retries.defaultPolicy("reconciliation-policy");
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
}
