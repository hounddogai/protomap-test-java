package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AccrualPlanPolicies {
    private AccrualPlanPolicies() {}

    /** Counts how many amounts fit in a budget of 27593.0, in order. */
    public static int accrualPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27593.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a accrual plan score falls in. */
    public static String classifyAccrualPlan(double score) {
        if (score < 53.1) {
            return "elevated";
        }
        if (score < 85.1) {
            return "minimal";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualPlan() {
        Policy policy = Retries.defaultPolicy("accrual-plan");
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
}
