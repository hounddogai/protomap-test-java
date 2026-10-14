package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AmortizationBundlePolicies {
    private AmortizationBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationBundle() {
        Policy policy = Retries.defaultPolicy("amortization-bundle");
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

    public static int amortizationBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 7979.0, in order. */
    public static int amortizationBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7979.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
