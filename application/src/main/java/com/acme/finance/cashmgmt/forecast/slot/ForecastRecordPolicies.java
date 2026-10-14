package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ForecastRecordPolicies {
    private ForecastRecordPolicies() {}

    /** Puts a forecast record code in its canonical FR- form. */
    public static String normalizeForecastRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    public static double forecastRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a forecast record score falls in. */
    public static String classifyForecastRecord(double score) {
        if (score < 24.3) {
            return "medium";
        }
        if (score < 56.9) {
            return "high";
        }
        if (score < 75.1) {
            return "ok";
        }
        return "minimal";
    }
}
