package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PolicyBreachRollupPolicies {
    private PolicyBreachRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachRollup() {
        Policy policy = Retries.defaultPolicy("policy-breach-rollup");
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

    /** Counts how many amounts fit in a budget of 87365.0, in order. */
    public static int policyBreachRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87365.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String policyBreachRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
