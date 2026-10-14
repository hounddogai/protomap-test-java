package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AmortizationClaimPolicies {
    private AmortizationClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationClaim() {
        Policy policy = Retries.defaultPolicy("amortization-claim");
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

    public static int amortizationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 48160.0, in order. */
    public static int amortizationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48160.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
