package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PeriodCloseSchedulePolicies {
    private PeriodCloseSchedulePolicies() {}

    /** Names the band a period close schedule score falls in. */
    public static String classifyPeriodCloseSchedule(double score) {
        if (score < 40.0) {
            return "medium";
        }
        if (score < 47.9) {
            return "ok";
        }
        if (score < 79.3) {
            return "critical";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseSchedule() {
        Policy policy = Retries.defaultPolicy("period-close-schedule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 69025.0, in order. */
    public static int periodCloseScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69025.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int periodCloseScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
