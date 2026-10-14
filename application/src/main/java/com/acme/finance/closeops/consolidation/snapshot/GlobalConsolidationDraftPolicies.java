package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalConsolidationDraftPolicies {
    private GlobalConsolidationDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 81595.0, in order. */
    public static int globalConsolidationDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81595.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalConsolidationDraft() {
        Policy policy = Retries.defaultPolicy("global-consolidation-draft");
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
}
