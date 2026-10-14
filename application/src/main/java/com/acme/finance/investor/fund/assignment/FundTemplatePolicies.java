package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundTemplatePolicies {
    private FundTemplatePolicies() {}

    public static String fundTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double fundTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int fundTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 10263.0, in order. */
    public static int fundTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10263.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
