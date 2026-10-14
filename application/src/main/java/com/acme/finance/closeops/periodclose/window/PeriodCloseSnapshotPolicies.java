package com.acme.finance.closeops.periodclose.window;

import java.util.Locale;

public final class PeriodCloseSnapshotPolicies {
    private PeriodCloseSnapshotPolicies() {}

    /** Names the band a period close snapshot score falls in. */
    public static String classifyPeriodCloseSnapshot(double score) {
        if (score < 11.2) {
            return "minimal";
        }
        if (score < 25.6) {
            return "medium";
        }
        return "ok";
    }

    /** Puts a period close snapshot code in its canonical PCS- form. */
    public static String normalizePeriodCloseSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }
}
