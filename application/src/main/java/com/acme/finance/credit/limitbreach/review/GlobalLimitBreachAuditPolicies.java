package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalLimitBreachAuditPolicies {
    private GlobalLimitBreachAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalLimitBreachAudit() {
        Policy policy = Retries.defaultPolicy("global-limit-breach-audit");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 46974.0, in order. */
    public static int globalLimitBreachAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46974.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int globalLimitBreachAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
