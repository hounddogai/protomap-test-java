package com.acme.finance.closeops.journal.batch;

import java.util.Locale;

public final class RollingJournalThresholdPolicies {
    private RollingJournalThresholdPolicies() {}

    /** Puts a rolling journal threshold code in its canonical RJT- form. */
    public static String normalizeRollingJournalThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RJT-")) {
            return clean;
        }
        return String.format("RJT-%s", clean.replace(" ", "-"));
    }

    public static int rollingJournalThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
