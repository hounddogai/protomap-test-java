package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.Locale;

public final class StatutoryReturnEntryPolicies {
    private StatutoryReturnEntryPolicies() {}

    /** Puts a statutory return entry code in its canonical SRE- form. */
    public static String normalizeStatutoryReturnEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRE-")) {
            return clean;
        }
        return String.format("SRE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a statutory return entry score falls in. */
    public static String classifyStatutoryReturnEntry(double score) {
        if (score < 38.6) {
            return "elevated";
        }
        if (score < 53.5) {
            return "minimal";
        }
        return "high";
    }
}
