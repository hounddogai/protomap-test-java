package com.acme.finance.credit.covenant.cycle;

import java.util.Locale;

public final class CovenantThresholdPolicies {
    private CovenantThresholdPolicies() {}

    /** Puts a covenant threshold code in its canonical CT- form. */
    public static String normalizeCovenantThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CT-")) {
            return clean;
        }
        return String.format("CT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a covenant threshold score falls in. */
    public static String classifyCovenantThreshold(double score) {
        if (score < 54.1) {
            return "ok";
        }
        if (score < 69.2) {
            return "high";
        }
        return "low";
    }
}
