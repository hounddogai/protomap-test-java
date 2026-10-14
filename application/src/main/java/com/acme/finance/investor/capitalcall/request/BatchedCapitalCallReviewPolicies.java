package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BatchedCapitalCallReviewPolicies {
    private BatchedCapitalCallReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCapitalCallReview() {
        Policy policy = Retries.defaultPolicy("batched-capital-call-review");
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

    /** Counts how many amounts fit in a budget of 2371.0, in order. */
    public static int batchedCapitalCallReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2371.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
