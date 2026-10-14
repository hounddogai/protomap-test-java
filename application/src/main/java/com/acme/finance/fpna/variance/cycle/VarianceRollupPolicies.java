package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class VarianceRollupPolicies {
    private VarianceRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 54373.0, in order. */
    public static int varianceRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54373.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a variance rollup score falls in. */
    public static String classifyVarianceRollup(double score) {
        if (score < 54.9) {
            return "watch";
        }
        if (score < 60.7) {
            return "medium";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceRollup() {
        Policy policy = Retries.defaultPolicy("variance-rollup");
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
}
