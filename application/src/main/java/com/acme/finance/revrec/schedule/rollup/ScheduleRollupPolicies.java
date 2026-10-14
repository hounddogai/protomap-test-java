package com.acme.finance.revrec.schedule.rollup;

import java.util.List;

public final class ScheduleRollupPolicies {
    private ScheduleRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 86613.0, in order. */
    public static int scheduleRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86613.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int scheduleRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a schedule rollup score falls in. */
    public static String classifyScheduleRollup(double score) {
        if (score < 30.9) {
            return "high";
        }
        if (score < 44.4) {
            return "minimal";
        }
        if (score < 49.0) {
            return "ok";
        }
        if (score < 65.3) {
            return "elevated";
        }
        return "watch";
    }
}
