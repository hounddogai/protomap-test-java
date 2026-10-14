package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationRollupPolicies {
    private AllocationRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationRollup() {
        Policy policy = Retries.defaultPolicy("allocation-rollup");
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

    /** Counts how many amounts fit in a budget of 42507.0, in order. */
    public static int allocationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42507.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double allocationRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a allocation rollup score falls in. */
    public static String classifyAllocationRollup(double score) {
        if (score < 30.3) {
            return "medium";
        }
        if (score < 57.9) {
            return "elevated";
        }
        if (score < 78.6) {
            return "critical";
        }
        return "minimal";
    }
}
