package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class JournalBatchPolicies {
    private JournalBatchPolicies() {}

    public static int journalBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String journalBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 65423.0, in order. */
    public static int journalBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65423.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a journal batch score falls in. */
    public static String classifyJournalBatch(double score) {
        if (score < 15.6) {
            return "elevated";
        }
        if (score < 29.5) {
            return "critical";
        }
        if (score < 80.0) {
            return "high";
        }
        return "watch";
    }
}
