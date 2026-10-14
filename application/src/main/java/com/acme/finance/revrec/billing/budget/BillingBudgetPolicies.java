package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BillingBudgetPolicies {
    private BillingBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingBudget() {
        Policy policy = Retries.defaultPolicy("billing-budget");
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

    public static int billingBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
