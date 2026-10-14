package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RemeasurementReviewPolicies {
    private RemeasurementReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementReview() {
        Policy policy = Retries.defaultPolicy("remeasurement-review");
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

    /** Counts how many amounts fit in a budget of 79730.0, in order. */
    public static int remeasurementReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79730.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String remeasurementReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
