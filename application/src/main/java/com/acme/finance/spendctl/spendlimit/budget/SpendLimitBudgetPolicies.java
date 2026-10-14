package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SpendLimitBudgetPolicies {
    private SpendLimitBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitBudget() {
        Policy policy = Retries.defaultPolicy("spend-limit-budget");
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

    public static int spendLimitBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
