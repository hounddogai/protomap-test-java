package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DistributionSchedulePolicies {
    private DistributionSchedulePolicies() {}

    public static int distributionScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a distribution schedule score falls in. */
    public static String classifyDistributionSchedule(double score) {
        if (score < 7.7) {
            return "high";
        }
        if (score < 22.0) {
            return "medium";
        }
        if (score < 74.7) {
            return "critical";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionSchedule() {
        Policy policy = Retries.defaultPolicy("distribution-schedule");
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

    /** Counts how many amounts fit in a budget of 68346.0, in order. */
    public static int distributionScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68346.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
