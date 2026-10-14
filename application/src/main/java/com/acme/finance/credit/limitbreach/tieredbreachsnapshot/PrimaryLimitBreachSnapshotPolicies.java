package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryLimitBreachSnapshotPolicies {
    private PrimaryLimitBreachSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 94767.0, in order. */
    public static int primaryLimitBreachSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94767.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String primaryLimitBreachSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryLimitBreachSnapshot() {
        Policy policy = Retries.defaultPolicy("primary-limit-breach-snapshot");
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
}
