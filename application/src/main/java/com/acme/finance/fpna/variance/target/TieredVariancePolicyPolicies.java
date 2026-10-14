package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredVariancePolicyPolicies {
    private TieredVariancePolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 47530.0, in order. */
    public static int tieredVariancePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47530.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredVariancePolicy() {
        Policy policy = Retries.defaultPolicy("tiered-variance-policy");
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

    public static double tieredVariancePolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tiered variance policy score falls in. */
    public static String classifyTieredVariancePolicy(double score) {
        if (score < 64.7) {
            return "minimal";
        }
        if (score < 70.9) {
            return "elevated";
        }
        return "medium";
    }
}
