package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedAllocationThresholdPolicies {
    private CappedAllocationThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedAllocationThreshold() {
        Policy policy = Retries.defaultPolicy("capped-allocation-threshold");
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

    public static double cappedAllocationThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String cappedAllocationThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 47953.0, in order. */
    public static int cappedAllocationThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47953.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
