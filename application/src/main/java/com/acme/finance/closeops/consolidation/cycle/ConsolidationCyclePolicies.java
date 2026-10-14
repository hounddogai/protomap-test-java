package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ConsolidationCyclePolicies {
    private ConsolidationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationCycle() {
        Policy policy = Retries.defaultPolicy("consolidation-cycle");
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

    /** Counts how many amounts fit in a budget of 81384.0, in order. */
    public static int consolidationCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81384.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double consolidationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int consolidationCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
