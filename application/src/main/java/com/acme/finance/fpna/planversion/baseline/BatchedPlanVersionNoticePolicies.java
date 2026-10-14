package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BatchedPlanVersionNoticePolicies {
    private BatchedPlanVersionNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 27181.0, in order. */
    public static int batchedPlanVersionNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27181.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double batchedPlanVersionNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedPlanVersionNotice() {
        Policy policy = Retries.defaultPolicy("batched-plan-version-notice");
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
