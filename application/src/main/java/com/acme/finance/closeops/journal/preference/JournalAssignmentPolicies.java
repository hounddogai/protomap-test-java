package com.acme.finance.closeops.journal.preference;

import java.util.Locale;

public final class JournalAssignmentPolicies {
    private JournalAssignmentPolicies() {}

    /** Puts a journal assignment code in its canonical JA- form. */
    public static String normalizeJournalAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JA-")) {
            return clean;
        }
        return String.format("JA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a journal assignment score falls in. */
    public static String classifyJournalAssignment(double score) {
        if (score < 27.9) {
            return "low";
        }
        if (score < 46.2) {
            return "ok";
        }
        return "critical";
    }
}
