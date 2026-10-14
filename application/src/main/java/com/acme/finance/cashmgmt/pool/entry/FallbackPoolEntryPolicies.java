package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackPoolEntryPolicies {
    private FallbackPoolEntryPolicies() {}

    public static String fallbackPoolEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPoolEntry() {
        Policy policy = Retries.defaultPolicy("fallback-pool-entry");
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

    /** Counts how many amounts fit in a budget of 64573.0, in order. */
    public static int fallbackPoolEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64573.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
