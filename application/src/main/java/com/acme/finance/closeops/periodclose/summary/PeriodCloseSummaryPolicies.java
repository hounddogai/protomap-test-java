package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseSummaryPolicies {
    private PeriodCloseSummaryPolicies() {}

    public static int periodCloseSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String periodCloseSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a period close summary code in its canonical PCS- form. */
    public static String normalizePeriodCloseSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 45528.0, in order. */
    public static int periodCloseSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45528.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
