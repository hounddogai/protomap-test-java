package com.acme.finance.investor.capitalcall.agreement;

import java.util.Locale;

public final class ManualCapitalCallMappingPolicies {
    private ManualCapitalCallMappingPolicies() {}

    /** Puts a manual capital call mapping code in its canonical MCCM- form. */
    public static String normalizeManualCapitalCallMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCCM-")) {
            return clean;
        }
        return String.format("MCCM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a manual capital call mapping score falls in. */
    public static String classifyManualCapitalCallMapping(double score) {
        if (score < 45.8) {
            return "watch";
        }
        if (score < 58.3) {
            return "critical";
        }
        return "low";
    }
}
