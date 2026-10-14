package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedPeriodCloseEstimatePolicies {
    private WeightedPeriodCloseEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPeriodCloseEstimate() {
        Policy policy = Retries.defaultPolicy("weighted-period-close-estimate");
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

    /** Counts how many amounts fit in a budget of 50792.0, in order. */
    public static int weightedPeriodCloseEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50792.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
