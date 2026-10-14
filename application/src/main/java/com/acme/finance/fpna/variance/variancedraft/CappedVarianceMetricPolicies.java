package com.acme.finance.fpna.variance.variancedraft;

import java.util.Locale;

public final class CappedVarianceMetricPolicies {
    private CappedVarianceMetricPolicies() {}

    /** Puts a capped variance metric code in its canonical CVM- form. */
    public static String normalizeCappedVarianceMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CVM-")) {
            return clean;
        }
        return String.format("CVM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a capped variance metric score falls in. */
    public static String classifyCappedVarianceMetric(double score) {
        if (score < 23.1) {
            return "ok";
        }
        if (score < 42.1) {
            return "elevated";
        }
        return "low";
    }
}
