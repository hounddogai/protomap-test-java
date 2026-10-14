package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DistributionThresholdPolicies {
    private DistributionThresholdPolicies() {}

    public static String distributionThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionThreshold() {
        Policy policy = Retries.defaultPolicy("distribution-threshold");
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

    /** Counts how many amounts fit in a budget of 46346.0, in order. */
    public static int distributionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46346.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
