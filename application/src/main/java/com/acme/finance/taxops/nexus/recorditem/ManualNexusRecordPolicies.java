package com.acme.finance.taxops.nexus.recorditem;

import java.util.Locale;

public final class ManualNexusRecordPolicies {
    private ManualNexusRecordPolicies() {}

    /** Names the band a manual nexus record score falls in. */
    public static String classifyManualNexusRecord(double score) {
        if (score < 62.7) {
            return "ok";
        }
        if (score < 85.4) {
            return "critical";
        }
        if (score < 87.6) {
            return "low";
        }
        return "minimal";
    }

    /** Puts a manual nexus record code in its canonical MNR- form. */
    public static String normalizeManualNexusRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MNR-")) {
            return clean;
        }
        return String.format("MNR-%s", clean.replace(" ", "-"));
    }
}
