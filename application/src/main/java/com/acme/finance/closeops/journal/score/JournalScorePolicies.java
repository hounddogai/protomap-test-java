package com.acme.finance.closeops.journal.score;

import java.util.List;
import java.util.Locale;

public final class JournalScorePolicies {
    private JournalScorePolicies() {}

    /** Puts a journal score code in its canonical JS- form. */
    public static String normalizeJournalScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JS-")) {
            return clean;
        }
        return String.format("JS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 26614.0, in order. */
    public static int journalScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26614.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a journal score score falls in. */
    public static String classifyJournalScore(double score) {
        if (score < 35.6) {
            return "low";
        }
        if (score < 55.5) {
            return "high";
        }
        if (score < 59.5) {
            return "watch";
        }
        if (score < 72.9) {
            return "minimal";
        }
        return "elevated";
    }
}
