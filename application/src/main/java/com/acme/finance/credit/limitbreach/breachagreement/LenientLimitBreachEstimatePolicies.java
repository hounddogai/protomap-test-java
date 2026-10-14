package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.Locale;

public final class LenientLimitBreachEstimatePolicies {
    private LenientLimitBreachEstimatePolicies() {}

    /** Puts a lenient limit breach estimate code in its canonical LLBE- form. */
    public static String normalizeLenientLimitBreachEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LLBE-")) {
            return clean;
        }
        return String.format("LLBE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient limit breach estimate score falls in. */
    public static String classifyLenientLimitBreachEstimate(double score) {
        if (score < 19.7) {
            return "critical";
        }
        if (score < 48.0) {
            return "low";
        }
        if (score < 63.8) {
            return "high";
        }
        return "ok";
    }
}
