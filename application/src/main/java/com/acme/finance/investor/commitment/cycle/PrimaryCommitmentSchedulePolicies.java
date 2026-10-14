package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryCommitmentSchedulePolicies {
    private PrimaryCommitmentSchedulePolicies() {}

    public static double primaryCommitmentScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 6779.0, in order. */
    public static int primaryCommitmentScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6779.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int primaryCommitmentScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryCommitmentSchedule() {
        Policy policy = Retries.defaultPolicy("primary-commitment-schedule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
