package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LenientSweepPolicyPolicies {
    private LenientSweepPolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientSweepPolicy() {
        Policy policy = Retries.defaultPolicy("lenient-sweep-policy");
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

    /** Counts how many amounts fit in a budget of 24084.0, in order. */
    public static int lenientSweepPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String lenientSweepPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
