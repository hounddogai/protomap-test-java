package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RenewalMetricPolicies {
    private RenewalMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 61007.0, in order. */
    public static int renewalMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61007.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int renewalMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalMetric() {
        Policy policy = Retries.defaultPolicy("renewal-metric");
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
