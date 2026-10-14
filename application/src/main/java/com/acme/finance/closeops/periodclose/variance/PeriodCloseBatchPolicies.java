package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PeriodCloseBatchPolicies {
    private PeriodCloseBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 54767.0, in order. */
    public static int periodCloseBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54767.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double periodCloseBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a period close batch score falls in. */
    public static String classifyPeriodCloseBatch(double score) {
        if (score < 19.1) {
            return "low";
        }
        if (score < 55.1) {
            return "medium";
        }
        if (score < 57.8) {
            return "minimal";
        }
        if (score < 94.2) {
            return "watch";
        }
        return "critical";
    }
}
