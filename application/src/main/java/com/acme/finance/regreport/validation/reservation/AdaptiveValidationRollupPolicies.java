package com.acme.finance.regreport.validation.reservation;

import java.util.Locale;

public final class AdaptiveValidationRollupPolicies {
    private AdaptiveValidationRollupPolicies() {}

    /** Names the band a adaptive validation rollup score falls in. */
    public static String classifyAdaptiveValidationRollup(double score) {
        if (score < 33.0) {
            return "low";
        }
        if (score < 68.8) {
            return "high";
        }
        if (score < 95.3) {
            return "critical";
        }
        return "minimal";
    }

    /** Puts a adaptive validation rollup code in its canonical AVR- form. */
    public static String normalizeAdaptiveValidationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AVR-")) {
            return clean;
        }
        return String.format("AVR-%s", clean.replace(" ", "-"));
    }
}
