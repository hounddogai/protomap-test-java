package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationMilestonePolicies {
    private AllocationMilestonePolicies() {}

    /** Names the band a allocation milestone score falls in. */
    public static String classifyAllocationMilestone(double score) {
        if (score < 32.2) {
            return "critical";
        }
        if (score < 67.9) {
            return "low";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 94986.0, in order. */
    public static int allocationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94986.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationMilestone() {
        Policy policy = Retries.defaultPolicy("allocation-milestone");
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
