package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CapitalCallDigestPolicies {
    private CapitalCallDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallDigest() {
        Policy policy = Retries.defaultPolicy("capital-call-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 24672.0, in order. */
    public static int capitalCallDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24672.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
