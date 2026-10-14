package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptivePoolSlotPolicies {
    private AdaptivePoolSlotPolicies() {}

    /** Puts a adaptive pool slot code in its canonical APS- form. */
    public static String normalizeAdaptivePoolSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("APS-")) {
            return clean;
        }
        return String.format("APS-%s", clean.replace(" ", "-"));
    }

    public static String adaptivePoolSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double adaptivePoolSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a adaptive pool slot score falls in. */
    public static String classifyAdaptivePoolSlot(double score) {
        if (score < 2.4) {
            return "low";
        }
        if (score < 47.7) {
            return "watch";
        }
        if (score < 72.7) {
            return "ok";
        }
        return "medium";
    }
}
