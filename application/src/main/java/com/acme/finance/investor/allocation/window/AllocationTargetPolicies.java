package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationTargetPolicies {
    private AllocationTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 38686.0, in order. */
    public static int allocationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a allocation target score falls in. */
    public static String classifyAllocationTarget(double score) {
        if (score < 8.3) {
            return "low";
        }
        if (score < 17.0) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationTarget() {
        Policy policy = Retries.defaultPolicy("allocation-target");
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

    public static String allocationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
