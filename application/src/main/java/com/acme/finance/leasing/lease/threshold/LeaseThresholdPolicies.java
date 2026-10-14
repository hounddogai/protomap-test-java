package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LeaseThresholdPolicies {
    private LeaseThresholdPolicies() {}

    /** Names the band a lease threshold score falls in. */
    public static String classifyLeaseThreshold(double score) {
        if (score < 30.7) {
            return "low";
        }
        if (score < 60.2) {
            return "medium";
        }
        if (score < 89.2) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLeaseThreshold() {
        Policy policy = Retries.defaultPolicy("lease-threshold");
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

    /** Counts how many amounts fit in a budget of 32584.0, in order. */
    public static int leaseThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32584.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
