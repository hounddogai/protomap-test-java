package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxReturnForecastPolicies {
    private TaxReturnForecastPolicies() {}

    public static String taxReturnForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double taxReturnForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tax return forecast code in its canonical TRF- form. */
    public static String normalizeTaxReturnForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRF-")) {
            return clean;
        }
        return String.format("TRF-%s", clean.replace(" ", "-"));
    }
}
