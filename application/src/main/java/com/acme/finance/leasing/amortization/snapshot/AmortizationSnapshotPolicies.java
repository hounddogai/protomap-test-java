package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AmortizationSnapshotPolicies {
    private AmortizationSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationSnapshot() {
        Policy policy = Retries.defaultPolicy("amortization-snapshot");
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

    /** Counts how many amounts fit in a budget of 54917.0, in order. */
    public static int amortizationSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54917.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String amortizationSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
