package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ScheduledNavAdjustmentPolicies {
    private ScheduledNavAdjustmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledNavAdjustment() {
        Policy policy = Retries.defaultPolicy("scheduled-nav-adjustment");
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

    public static double scheduledNavAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 30160.0, in order. */
    public static int scheduledNavAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30160.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
