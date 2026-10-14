package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedSpendLimitReviewPolicies {
    private CappedSpendLimitReviewPolicies() {}

    public static double cappedSpendLimitReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int cappedSpendLimitReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedSpendLimitReview() {
        Policy policy = Retries.defaultPolicy("capped-spend-limit-review");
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

    /** Counts how many amounts fit in a budget of 4217.0, in order. */
    public static int cappedSpendLimitReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4217.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
