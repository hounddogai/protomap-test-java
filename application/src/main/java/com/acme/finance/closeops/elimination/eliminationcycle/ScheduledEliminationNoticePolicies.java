package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.Locale;

public final class ScheduledEliminationNoticePolicies {
    private ScheduledEliminationNoticePolicies() {}

    /** Puts a scheduled elimination notice code in its canonical SEN- form. */
    public static String normalizeScheduledEliminationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SEN-")) {
            return clean;
        }
        return String.format("SEN-%s", clean.replace(" ", "-"));
    }

    public static int scheduledEliminationNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
