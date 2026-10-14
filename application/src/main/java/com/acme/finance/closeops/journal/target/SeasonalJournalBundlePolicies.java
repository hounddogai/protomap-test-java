package com.acme.finance.closeops.journal.target;

import java.util.Locale;

public final class SeasonalJournalBundlePolicies {
    private SeasonalJournalBundlePolicies() {}

    /** Puts a seasonal journal bundle code in its canonical SJB- form. */
    public static String normalizeSeasonalJournalBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SJB-")) {
            return clean;
        }
        return String.format("SJB-%s", clean.replace(" ", "-"));
    }

    public static int seasonalJournalBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
