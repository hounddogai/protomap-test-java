package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastTierPolicies {
    private ForecastTierPolicies() {}

    public static double forecastTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a forecast tier score falls in. */
    public static String classifyForecastTier(double score) {
        if (score < 24.7) {
            return "high";
        }
        if (score < 39.9) {
            return "minimal";
        }
        if (score < 70.4) {
            return "critical";
        }
        if (score < 71.5) {
            return "watch";
        }
        return "low";
    }

    /** Puts a forecast tier code in its canonical FT- form. */
    public static String normalizeForecastTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FT-")) {
            return clean;
        }
        return String.format("FT-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeForecastTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
