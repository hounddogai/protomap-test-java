package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackReconciliationDraftPolicies {
    private FallbackReconciliationDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackReconciliationDraft() {
        Policy policy = Retries.defaultPolicy("fallback-reconciliation-draft");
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

    public static int fallbackReconciliationDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 89880.0, in order. */
    public static int fallbackReconciliationDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89880.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
