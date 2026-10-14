package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ConsolidationRollupPolicies {
    private ConsolidationRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationRollup() {
        Policy policy = Retries.defaultPolicy("consolidation-rollup");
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

    public static int consolidationRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String consolidationRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 97380.0, in order. */
    public static int consolidationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97380.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
