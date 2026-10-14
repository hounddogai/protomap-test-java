package com.acme.finance.closeops.journal.policy;

import java.util.Locale;

public final class JournalPolicyPolicies {
    private JournalPolicyPolicies() {}

    /** Puts a journal policy code in its canonical JP- form. */
    public static String normalizeJournalPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JP-")) {
            return clean;
        }
        return String.format("JP-%s", clean.replace(" ", "-"));
    }

    public static int journalPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
