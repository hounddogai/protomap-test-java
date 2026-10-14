package com.acme.finance.closeops.journal.baseline;

import java.util.List;

public final class JournalBaselinePolicies {
    private JournalBaselinePolicies() {}

    /** Names the band a journal baseline score falls in. */
    public static String classifyJournalBaseline(double score) {
        if (score < 49.7) {
            return "minimal";
        }
        if (score < 52.6) {
            return "elevated";
        }
        if (score < 60.1) {
            return "high";
        }
        if (score < 78.8) {
            return "low";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 3746.0, in order. */
    public static int journalBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3746.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int journalBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
