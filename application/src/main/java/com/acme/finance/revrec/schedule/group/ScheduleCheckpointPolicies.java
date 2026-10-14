package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScheduleCheckpointPolicies {
    private ScheduleCheckpointPolicies() {}

    public static String scheduleCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 43924.0, in order. */
    public static int scheduleCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43924.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
