package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReconciliationRequestPolicies {
    private ReconciliationRequestPolicies() {}

    /** Names the band a reconciliation request score falls in. */
    public static String classifyReconciliationRequest(double score) {
        if (score < 56.5) {
            return "elevated";
        }
        if (score < 73.3) {
            return "ok";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 14314.0, in order. */
    public static int reconciliationRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14314.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationRequest() {
        Policy policy = Retries.defaultPolicy("reconciliation-request");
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
}
