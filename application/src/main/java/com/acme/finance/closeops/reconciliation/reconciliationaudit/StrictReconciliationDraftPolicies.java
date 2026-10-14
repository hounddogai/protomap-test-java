package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictReconciliationDraftPolicies {
    private StrictReconciliationDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictReconciliationDraft() {
        Policy policy = Retries.defaultPolicy("strict-reconciliation-draft");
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

    public static double strictReconciliationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
