package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.Locale;

public final class ConsolidationRecordPolicies {
    private ConsolidationRecordPolicies() {}

    /** Puts a consolidation record code in its canonical CR- form. */
    public static String normalizeConsolidationRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }

    public static int consolidationRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
