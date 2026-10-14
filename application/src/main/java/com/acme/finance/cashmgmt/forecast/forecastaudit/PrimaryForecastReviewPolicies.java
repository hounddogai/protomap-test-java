package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PrimaryForecastReviewPolicies {
    private PrimaryForecastReviewPolicies() {}

    public static double primaryForecastReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a primary forecast review score falls in. */
    public static String classifyPrimaryForecastReview(double score) {
        if (score < 40.9) {
            return "high";
        }
        if (score < 46.5) {
            return "watch";
        }
        if (score < 85.9) {
            return "ok";
        }
        if (score < 98.7) {
            return "low";
        }
        return "elevated";
    }

    /** Puts a primary forecast review code in its canonical PFR- form. */
    public static String normalizePrimaryForecastReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PFR-")) {
            return clean;
        }
        return String.format("PFR-%s", clean.replace(" ", "-"));
    }
}
