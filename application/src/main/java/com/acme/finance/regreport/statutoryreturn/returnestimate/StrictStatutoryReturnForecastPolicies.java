package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictStatutoryReturnForecastPolicies {
    private StrictStatutoryReturnForecastPolicies() {}

    /** Puts a strict statutory return forecast code in its canonical SSRF- form. */
    public static String normalizeStrictStatutoryReturnForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSRF-")) {
            return clean;
        }
        return String.format("SSRF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict statutory return forecast score falls in. */
    public static String classifyStrictStatutoryReturnForecast(double score) {
        if (score < 61.1) {
            return "low";
        }
        if (score < 94.1) {
            return "critical";
        }
        return "minimal";
    }

    public static double strictStatutoryReturnForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
