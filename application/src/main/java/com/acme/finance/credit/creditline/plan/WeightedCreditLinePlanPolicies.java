package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedCreditLinePlanPolicies {
    private WeightedCreditLinePlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedCreditLinePlan() {
        Policy policy = Retries.defaultPolicy("weighted-credit-line-plan");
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

    public static int weightedCreditLinePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 53021.0, in order. */
    public static int weightedCreditLinePlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53021.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
