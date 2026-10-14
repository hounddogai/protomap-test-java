package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackBankStatementReviewPolicies {
    private FallbackBankStatementReviewPolicies() {}

    public static double fallbackBankStatementReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackBankStatementReview() {
        Policy policy = Retries.defaultPolicy("fallback-bank-statement-review");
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

    /** Counts how many amounts fit in a budget of 23673.0, in order. */
    public static int fallbackBankStatementReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23673.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
