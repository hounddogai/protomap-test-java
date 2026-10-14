package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredLimitBreachGroupPolicies {
    private TieredLimitBreachGroupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredLimitBreachGroup() {
        Policy policy = Retries.defaultPolicy("tiered-limit-breach-group");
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

    /** Counts how many amounts fit in a budget of 41690.0, in order. */
    public static int tieredLimitBreachGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41690.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
