package com.acme.finance.credit.rating.request;

import java.util.Locale;

public final class RatingForecastPolicies {
    private RatingForecastPolicies() {}

    /** Puts a rating forecast code in its canonical RF- form. */
    public static String normalizeRatingForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RF-")) {
            return clean;
        }
        return String.format("RF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rating forecast score falls in. */
    public static String classifyRatingForecast(double score) {
        if (score < 67.1) {
            return "medium";
        }
        if (score < 72.0) {
            return "minimal";
        }
        return "high";
    }

    public static int ratingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
