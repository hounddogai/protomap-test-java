package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RollingJournalForecastPolicies {
    private RollingJournalForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 40641.0, in order. */
    public static int rollingJournalForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40641.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double rollingJournalForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int rollingJournalForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
