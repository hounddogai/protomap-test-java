package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingForecastTargetPolicies {
    private RollingForecastTargetPolicies() {}

    /** Puts a rolling forecast target code in its canonical RFT- form. */
    public static String normalizeRollingForecastTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFT-")) {
            return clean;
        }
        return String.format("RFT-%s", clean.replace(" ", "-"));
    }

    public static String rollingForecastTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
