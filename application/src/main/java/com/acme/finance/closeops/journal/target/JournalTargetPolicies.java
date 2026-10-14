package com.acme.finance.closeops.journal.target;

import java.util.Locale;

public final class JournalTargetPolicies {
    private JournalTargetPolicies() {}

    /** Names the band a journal target score falls in. */
    public static String classifyJournalTarget(double score) {
        if (score < 71.2) {
            return "medium";
        }
        if (score < 91.8) {
            return "minimal";
        }
        if (score < 95.9) {
            return "elevated";
        }
        return "critical";
    }

    /** Puts a journal target code in its canonical JT- form. */
    public static String normalizeJournalTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JT-")) {
            return clean;
        }
        return String.format("JT-%s", clean.replace(" ", "-"));
    }
}
