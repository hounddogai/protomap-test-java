package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplateMilestonePolicies {
    private TemplateMilestonePolicies() {}

    public static int templateMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static double templateMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String templateMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 23698.0, in order. */
    public static int templateMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23698.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
