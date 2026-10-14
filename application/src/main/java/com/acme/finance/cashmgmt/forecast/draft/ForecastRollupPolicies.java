package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ForecastRollupPolicies {
    private ForecastRollupPolicies() {}

    /** Names the band a forecast rollup score falls in. */
    public static String classifyForecastRollup(double score) {
        if (score < 2.9) {
            return "ok";
        }
        if (score < 24.6) {
            return "critical";
        }
        return "high";
    }

    /** Puts a forecast rollup code in its canonical FR- form. */
    public static String normalizeForecastRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    public static String forecastRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int forecastRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
