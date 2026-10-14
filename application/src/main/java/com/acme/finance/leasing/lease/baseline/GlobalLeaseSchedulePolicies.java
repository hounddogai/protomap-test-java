package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalLeaseSchedulePolicies {
    private GlobalLeaseSchedulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalLeaseSchedule() {
        Policy policy = Retries.defaultPolicy("global-lease-schedule");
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

    /** Counts how many amounts fit in a budget of 91686.0, in order. */
    public static int globalLeaseScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double globalLeaseScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
