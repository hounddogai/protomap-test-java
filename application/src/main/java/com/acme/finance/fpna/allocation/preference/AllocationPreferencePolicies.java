package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationPreferencePolicies {
    private AllocationPreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationPreference() {
        Policy policy = Retries.defaultPolicy("allocation-preference");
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

    public static double allocationPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 97478.0, in order. */
    public static int allocationPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97478.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
