package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryPoolBudgetPolicies {
    private PrimaryPoolBudgetPolicies() {}

    /** Names the band a primary pool budget score falls in. */
    public static String classifyPrimaryPoolBudget(double score) {
        if (score < 26.2) {
            return "watch";
        }
        if (score < 42.5) {
            return "minimal";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryPoolBudget() {
        Policy policy = Retries.defaultPolicy("primary-pool-budget");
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

    /** Counts how many amounts fit in a budget of 13643.0, in order. */
    public static int primaryPoolBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13643.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String primaryPoolBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
