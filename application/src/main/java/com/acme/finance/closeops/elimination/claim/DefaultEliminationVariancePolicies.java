package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DefaultEliminationVariancePolicies {
    private DefaultEliminationVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultEliminationVariance() {
        Policy policy = Retries.defaultPolicy("default-elimination-variance");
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

    /** Counts how many amounts fit in a budget of 43999.0, in order. */
    public static int defaultEliminationVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43999.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String defaultEliminationVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
