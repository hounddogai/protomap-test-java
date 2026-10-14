package com.acme.finance.credit.rating.draft;

import java.util.Locale;

public final class LenientRatingForecastPolicies {
    private LenientRatingForecastPolicies() {}

    /** Puts a lenient rating forecast code in its canonical LRF- form. */
    public static String normalizeLenientRatingForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRF-")) {
            return clean;
        }
        return String.format("LRF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient rating forecast score falls in. */
    public static String classifyLenientRatingForecast(double score) {
        if (score < 1.5) {
            return "low";
        }
        if (score < 21.3) {
            return "critical";
        }
        if (score < 29.4) {
            return "watch";
        }
        if (score < 97.5) {
            return "high";
        }
        return "ok";
    }
}
