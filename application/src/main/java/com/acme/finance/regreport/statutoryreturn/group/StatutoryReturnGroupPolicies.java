package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StatutoryReturnGroupPolicies {
    private StatutoryReturnGroupPolicies() {}

    public static double statutoryReturnGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int statutoryReturnGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String statutoryReturnGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 9149.0, in order. */
    public static int statutoryReturnGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9149.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
