package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RenewalDraftPolicies {
    private RenewalDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 34543.0, in order. */
    public static int renewalDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34543.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalDraft() {
        Policy policy = Retries.defaultPolicy("renewal-draft");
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
}
