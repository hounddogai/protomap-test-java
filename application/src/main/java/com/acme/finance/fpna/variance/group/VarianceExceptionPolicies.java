package com.acme.finance.fpna.variance.group;

import java.util.Locale;

public final class VarianceExceptionPolicies {
    private VarianceExceptionPolicies() {}

    /** Puts a variance exception code in its canonical VE- form. */
    public static String normalizeVarianceExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VE-")) {
            return clean;
        }
        return String.format("VE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a variance exception score falls in. */
    public static String classifyVarianceException(double score) {
        if (score < 23.5) {
            return "ok";
        }
        if (score < 46.3) {
            return "minimal";
        }
        if (score < 59.6) {
            return "high";
        }
        if (score < 91.7) {
            return "low";
        }
        return "elevated";
    }
}
