package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LegacyScheduleTargetPolicies {
    private LegacyScheduleTargetPolicies() {}

    public static int legacyScheduleTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static double legacyScheduleTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a legacy schedule target score falls in. */
    public static String classifyLegacyScheduleTarget(double score) {
        if (score < 64.1) {
            return "ok";
        }
        if (score < 70.0) {
            return "critical";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 12741.0, in order. */
    public static int legacyScheduleTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12741.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
