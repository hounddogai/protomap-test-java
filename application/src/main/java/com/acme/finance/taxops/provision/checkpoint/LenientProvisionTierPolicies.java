package com.acme.finance.taxops.provision.checkpoint;

import java.util.Locale;

public final class LenientProvisionTierPolicies {
    private LenientProvisionTierPolicies() {}

    /** Names the band a lenient provision tier score falls in. */
    public static String classifyLenientProvisionTier(double score) {
        if (score < 14.6) {
            return "watch";
        }
        if (score < 71.2) {
            return "high";
        }
        return "critical";
    }

    /** Puts a lenient provision tier code in its canonical LPT- form. */
    public static String normalizeLenientProvisionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPT-")) {
            return clean;
        }
        return String.format("LPT-%s", clean.replace(" ", "-"));
    }
}
