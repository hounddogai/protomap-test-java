package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplateRecordPolicies {
    private TemplateRecordPolicies() {}

    public static double templateRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int templateRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 56199.0, in order. */
    public static int templateRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56199.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String templateRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
