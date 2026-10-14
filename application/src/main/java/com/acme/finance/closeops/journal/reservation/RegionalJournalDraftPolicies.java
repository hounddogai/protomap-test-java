package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalJournalDraftPolicies {
    private RegionalJournalDraftPolicies() {}

    /** Names the band a regional journal draft score falls in. */
    public static String classifyRegionalJournalDraft(double score) {
        if (score < 14.8) {
            return "ok";
        }
        if (score < 75.7) {
            return "critical";
        }
        if (score < 97.5) {
            return "elevated";
        }
        return "minimal";
    }

    public static int regionalJournalDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String regionalJournalDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 57862.0, in order. */
    public static int regionalJournalDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57862.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
