package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReconciliationRollupPolicies {
    private ReconciliationRollupPolicies() {}

    /** Names the band a reconciliation rollup score falls in. */
    public static String classifyReconciliationRollup(double score) {
        if (score < 4.4) {
            return "medium";
        }
        if (score < 86.7) {
            return "ok";
        }
        if (score < 98.9) {
            return "elevated";
        }
        return "high";
    }

    public static int reconciliationRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 17482.0, in order. */
    public static int reconciliationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17482.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationRollup() {
        Policy policy = Retries.defaultPolicy("reconciliation-rollup");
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
