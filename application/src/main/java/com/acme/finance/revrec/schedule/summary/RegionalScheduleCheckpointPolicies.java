package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RegionalScheduleCheckpointPolicies {
    private RegionalScheduleCheckpointPolicies() {}

    public static int regionalScheduleCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 31057.0, in order. */
    public static int regionalScheduleCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31057.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalScheduleCheckpoint() {
        Policy policy = Retries.defaultPolicy("regional-schedule-checkpoint");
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
