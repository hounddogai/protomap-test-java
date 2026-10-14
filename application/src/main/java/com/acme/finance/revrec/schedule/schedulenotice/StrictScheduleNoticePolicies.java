package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StrictScheduleNoticePolicies {
    private StrictScheduleNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictScheduleNotice() {
        Policy policy = Retries.defaultPolicy("strict-schedule-notice");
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

    public static int strictScheduleNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double strictScheduleNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 85316.0, in order. */
    public static int strictScheduleNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85316.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
