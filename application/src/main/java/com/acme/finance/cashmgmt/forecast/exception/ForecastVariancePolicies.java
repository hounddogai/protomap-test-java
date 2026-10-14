package com.acme.finance.cashmgmt.forecast.exception;

import java.util.Locale;

public final class ForecastVariancePolicies {
    private ForecastVariancePolicies() {}

    /** Puts a forecast variance code in its canonical FV- form. */
    public static String normalizeForecastVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FV-")) {
            return clean;
        }
        return String.format("FV-%s", clean.replace(" ", "-"));
    }

    /** Names the band a forecast variance score falls in. */
    public static String classifyForecastVariance(double score) {
        if (score < 18.3) {
            return "watch";
        }
        if (score < 50.7) {
            return "ok";
        }
        return "high";
    }
}
