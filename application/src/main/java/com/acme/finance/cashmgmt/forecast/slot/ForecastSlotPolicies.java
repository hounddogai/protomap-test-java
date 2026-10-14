package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ForecastSlotPolicies {
    private ForecastSlotPolicies() {}

    /** Names the band a forecast slot score falls in. */
    public static String classifyForecastSlot(double score) {
        if (score < 77.0) {
            return "watch";
        }
        if (score < 81.4) {
            return "low";
        }
        return "minimal";
    }

    public static double forecastSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a forecast slot code in its canonical FS- form. */
    public static String normalizeForecastSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FS-")) {
            return clean;
        }
        return String.format("FS-%s", clean.replace(" ", "-"));
    }
}
