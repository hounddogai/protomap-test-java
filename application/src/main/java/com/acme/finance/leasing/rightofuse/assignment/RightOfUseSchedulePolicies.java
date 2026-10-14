package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RightOfUseSchedulePolicies {
    private RightOfUseSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 60043.0, in order. */
    public static int rightOfUseScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60043.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double rightOfUseScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRightOfUseSchedule() {
        Policy policy = Retries.defaultPolicy("right-of-use-schedule");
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
}
