package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalWithholdingThresholdPolicies {
    private GlobalWithholdingThresholdPolicies() {}

    public static double globalWithholdingThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalWithholdingThreshold() {
        Policy policy = Retries.defaultPolicy("global-withholding-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 98853.0, in order. */
    public static int globalWithholdingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98853.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
