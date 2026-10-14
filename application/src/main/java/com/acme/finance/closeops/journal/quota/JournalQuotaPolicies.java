package com.acme.finance.closeops.journal.quota;

import java.util.List;
import java.util.Locale;

public final class JournalQuotaPolicies {
    private JournalQuotaPolicies() {}

    public static int journalQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a journal quota code in its canonical JQ- form. */
    public static String normalizeJournalQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JQ-")) {
            return clean;
        }
        return String.format("JQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 17838.0, in order. */
    public static int journalQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17838.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a journal quota score falls in. */
    public static String classifyJournalQuota(double score) {
        if (score < 14.5) {
            return "minimal";
        }
        if (score < 27.9) {
            return "medium";
        }
        if (score < 88.6) {
            return "elevated";
        }
        if (score < 93.5) {
            return "high";
        }
        return "watch";
    }
}
