package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AmortizationRequestPolicies {
    private AmortizationRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 34409.0, in order. */
    public static int amortizationRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34409.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationRequest() {
        Policy policy = Retries.defaultPolicy("amortization-request");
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
}
