package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RollingLeaseMetricPolicies {
    private RollingLeaseMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingLeaseMetric() {
        Policy policy = Retries.defaultPolicy("rolling-lease-metric");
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

    /** Counts how many amounts fit in a budget of 4876.0, in order. */
    public static int rollingLeaseMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4876.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
