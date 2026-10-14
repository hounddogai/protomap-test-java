package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.Locale;

public final class RollingStatutoryReturnSummaryPolicies {
    private RollingStatutoryReturnSummaryPolicies() {}

    /** Puts a rolling statutory return summary code in its canonical RSRS- form. */
    public static String normalizeRollingStatutoryReturnSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSRS-")) {
            return clean;
        }
        return String.format("RSRS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rolling statutory return summary score falls in. */
    public static String classifyRollingStatutoryReturnSummary(double score) {
        if (score < 16.4) {
            return "medium";
        }
        if (score < 17.2) {
            return "critical";
        }
        if (score < 29.7) {
            return "elevated";
        }
        if (score < 94.6) {
            return "ok";
        }
        return "minimal";
    }
}
