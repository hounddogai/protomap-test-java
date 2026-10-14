package com.acme.finance.taxops.provision.group;

import java.util.Locale;

public final class ProvisionEntryPolicies {
    private ProvisionEntryPolicies() {}

    /** Names the band a provision entry score falls in. */
    public static String classifyProvisionEntry(double score) {
        if (score < 56.6) {
            return "critical";
        }
        if (score < 97.0) {
            return "elevated";
        }
        return "low";
    }

    /** Puts a provision entry code in its canonical PE- form. */
    public static String normalizeProvisionEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PE-")) {
            return clean;
        }
        return String.format("PE-%s", clean.replace(" ", "-"));
    }
}
