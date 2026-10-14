package com.acme.finance.taxops.nexus.plan;

import java.util.Locale;

public final class NexusProfilePolicies {
    private NexusProfilePolicies() {}

    /** Puts a nexus profile code in its canonical NP- form. */
    public static String normalizeNexusProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NP-")) {
            return clean;
        }
        return String.format("NP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a nexus profile score falls in. */
    public static String classifyNexusProfile(double score) {
        if (score < 71.2) {
            return "low";
        }
        if (score < 95.1) {
            return "minimal";
        }
        if (score < 99.3) {
            return "elevated";
        }
        return "watch";
    }
}
