package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FilingEntryPolicies {
    private FilingEntryPolicies() {}

    public static int filingEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 15755.0, in order. */
    public static int filingEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15755.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double filingEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String filingEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
