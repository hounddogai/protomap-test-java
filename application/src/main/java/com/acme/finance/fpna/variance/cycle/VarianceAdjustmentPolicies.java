package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class VarianceAdjustmentPolicies {
    private VarianceAdjustmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceAdjustment() {
        Policy policy = Retries.defaultPolicy("variance-adjustment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double varianceAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 92618.0, in order. */
    public static int varianceAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92618.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
