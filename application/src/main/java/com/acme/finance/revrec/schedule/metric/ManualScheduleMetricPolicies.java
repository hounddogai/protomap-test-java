package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ManualScheduleMetricPolicies {
    private ManualScheduleMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 54725.0, in order. */
    public static int manualScheduleMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54725.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualScheduleMetric() {
        Policy policy = Retries.defaultPolicy("manual-schedule-metric");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
