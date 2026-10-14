package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledAllocationCyclePolicies {
    private ScheduledAllocationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledAllocationCycle() {
        Policy policy = Retries.defaultPolicy("scheduled-allocation-cycle");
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

    public static String scheduledAllocationCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double scheduledAllocationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
