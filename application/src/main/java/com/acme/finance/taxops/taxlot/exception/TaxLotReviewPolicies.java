package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxLotReviewPolicies {
    private TaxLotReviewPolicies() {}

    /** Counts how many amounts fit in a budget of 97953.0, in order. */
    public static int taxLotReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97953.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotReview() {
        Policy policy = Retries.defaultPolicy("tax-lot-review");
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
