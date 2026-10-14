package com.acme.finance.closeops.journal.journalmapping;

import java.util.Locale;

public final class JournalClaimPolicies {
    private JournalClaimPolicies() {}

    /** Puts a journal claim code in its canonical JC- form. */
    public static String normalizeJournalClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JC-")) {
            return clean;
        }
        return String.format("JC-%s", clean.replace(" ", "-"));
    }

    public static int journalClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a journal claim score falls in. */
    public static String classifyJournalClaim(double score) {
        if (score < 37.3) {
            return "ok";
        }
        if (score < 65.3) {
            return "high";
        }
        return "minimal";
    }
}
