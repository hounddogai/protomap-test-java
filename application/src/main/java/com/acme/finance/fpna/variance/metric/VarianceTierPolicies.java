package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class VarianceTierPolicies {
    private VarianceTierPolicies() {}

    public static String varianceTierBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double varianceTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a variance tier code in its canonical VT- form. */
    public static String normalizeVarianceTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VT-")) {
            return clean;
        }
        return String.format("VT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a variance tier score falls in. */
    public static String classifyVarianceTier(double score) {
        if (score < 48.6) {
            return "ok";
        }
        if (score < 64.0) {
            return "watch";
        }
        if (score < 80.9) {
            return "medium";
        }
        return "critical";
    }
}
