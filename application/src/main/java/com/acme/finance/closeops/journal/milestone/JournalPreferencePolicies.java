package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class JournalPreferencePolicies {
    private JournalPreferencePolicies() {}

    public static int journalPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 31991.0, in order. */
    public static int journalPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31991.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String journalPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
