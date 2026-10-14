package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CreditLineGroupPolicies {
    private CreditLineGroupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineGroup() {
        Policy policy = Retries.defaultPolicy("credit-line-group");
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

    /** Counts how many amounts fit in a budget of 69621.0, in order. */
    public static int creditLineGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69621.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
