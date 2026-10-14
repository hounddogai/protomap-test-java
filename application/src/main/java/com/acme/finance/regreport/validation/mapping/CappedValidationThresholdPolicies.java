package com.acme.finance.regreport.validation.mapping;

import java.util.Locale;

public final class CappedValidationThresholdPolicies {
    private CappedValidationThresholdPolicies() {}

    /** Names the band a capped validation threshold score falls in. */
    public static String classifyCappedValidationThreshold(double score) {
        if (score < 24.6) {
            return "minimal";
        }
        if (score < 38.5) {
            return "elevated";
        }
        if (score < 61.3) {
            return "watch";
        }
        return "low";
    }

    /** Puts a capped validation threshold code in its canonical CVT- form. */
    public static String normalizeCappedValidationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CVT-")) {
            return clean;
        }
        return String.format("CVT-%s", clean.replace(" ", "-"));
    }
}
