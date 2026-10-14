package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ForecastTargetPolicies {
    private ForecastTargetPolicies() {}

    /** Puts a forecast target code in its canonical FT- form. */
    public static String normalizeForecastTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FT-")) {
            return clean;
        }
        return String.format("FT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a forecast target score falls in. */
    public static String classifyForecastTarget(double score) {
        if (score < 13.2) {
            return "high";
        }
        if (score < 42.6) {
            return "elevated";
        }
        if (score < 80.2) {
            return "medium";
        }
        return "low";
    }

    public static double forecastTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
