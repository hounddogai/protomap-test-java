package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.Locale;

public final class SeasonalRatingWindowPolicies {
    private SeasonalRatingWindowPolicies() {}

    /** Names the band a seasonal rating window score falls in. */
    public static String classifySeasonalRatingWindow(double score) {
        if (score < 43.6) {
            return "elevated";
        }
        if (score < 70.5) {
            return "critical";
        }
        if (score < 78.1) {
            return "medium";
        }
        if (score < 93.7) {
            return "ok";
        }
        return "watch";
    }

    /** Puts a seasonal rating window code in its canonical SRW- form. */
    public static String normalizeSeasonalRatingWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRW-")) {
            return clean;
        }
        return String.format("SRW-%s", clean.replace(" ", "-"));
    }
}
