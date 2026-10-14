package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BatchedRenewalRulePolicies {
    private BatchedRenewalRulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedRenewalRule() {
        Policy policy = Retries.defaultPolicy("batched-renewal-rule");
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

    /** Counts how many amounts fit in a budget of 52139.0, in order. */
    public static int batchedRenewalRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52139.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
