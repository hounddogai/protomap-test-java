package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredSweepForecastPolicies {
    private TieredSweepForecastPolicies() {}

    /** Puts a tiered sweep forecast code in its canonical TSF- form. */
    public static String normalizeTieredSweepForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSF-")) {
            return clean;
        }
        return String.format("TSF-%s", clean.replace(" ", "-"));
    }

    public static double tieredSweepForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
