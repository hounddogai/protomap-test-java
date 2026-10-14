package com.acme.finance.closeops.reconciliation.audit;

import java.util.Locale;

public final class ReconciliationSchedulePolicies {
    private ReconciliationSchedulePolicies() {}

    /** Puts a reconciliation schedule code in its canonical RS- form. */
    public static String normalizeReconciliationScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a reconciliation schedule score falls in. */
    public static String classifyReconciliationSchedule(double score) {
        if (score < 48.6) {
            return "minimal";
        }
        if (score < 88.8) {
            return "watch";
        }
        return "low";
    }

    public static int reconciliationScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
