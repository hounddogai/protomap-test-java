package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ScheduledFundVariancePolicies {
    private ScheduledFundVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledFundVariance() {
        Policy policy = Retries.defaultPolicy("scheduled-fund-variance");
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

    public static double scheduledFundVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 17960.0, in order. */
    public static int scheduledFundVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17960.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a scheduled fund variance score falls in. */
    public static String classifyScheduledFundVariance(double score) {
        if (score < 14.7) {
            return "critical";
        }
        if (score < 68.8) {
            return "elevated";
        }
        return "low";
    }
}
