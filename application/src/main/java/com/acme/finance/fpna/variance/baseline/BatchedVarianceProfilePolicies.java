package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BatchedVarianceProfilePolicies {
    private BatchedVarianceProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedVarianceProfile() {
        Policy policy = Retries.defaultPolicy("batched-variance-profile");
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

    /** Counts how many amounts fit in a budget of 92998.0, in order. */
    public static int batchedVarianceProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92998.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String batchedVarianceProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int batchedVarianceProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
