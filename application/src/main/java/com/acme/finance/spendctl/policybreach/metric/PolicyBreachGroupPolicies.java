package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PolicyBreachGroupPolicies {
    private PolicyBreachGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 48369.0, in order. */
    public static int policyBreachGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48369.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int policyBreachGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachGroup() {
        Policy policy = Retries.defaultPolicy("policy-breach-group");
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
