package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryStatutoryReturnBatchPolicies {
    private PrimaryStatutoryReturnBatchPolicies() {}

    public static double primaryStatutoryReturnBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int primaryStatutoryReturnBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String primaryStatutoryReturnBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 24299.0, in order. */
    public static int primaryStatutoryReturnBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24299.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
