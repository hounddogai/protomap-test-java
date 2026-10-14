package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientRemeasurementWindowPolicies {
    private LenientRemeasurementWindowPolicies() {}

    /** Puts a lenient remeasurement window code in its canonical LRW- form. */
    public static String normalizeLenientRemeasurementWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRW-")) {
            return clean;
        }
        return String.format("LRW-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient remeasurement window score falls in. */
    public static String classifyLenientRemeasurementWindow(double score) {
        if (score < 38.1) {
            return "critical";
        }
        if (score < 52.9) {
            return "watch";
        }
        if (score < 80.6) {
            return "high";
        }
        return "low";
    }

    public static double lenientRemeasurementWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
