package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PeriodCloseTierPolicies {
    private PeriodCloseTierPolicies() {}

    public static double periodCloseTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseTier() {
        Policy policy = Retries.defaultPolicy("period-close-tier");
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

    /** Counts how many amounts fit in a budget of 1835.0, in order. */
    public static int periodCloseTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1835.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
