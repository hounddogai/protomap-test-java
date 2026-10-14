package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LegacyCovenantForecastPolicies {
    private LegacyCovenantForecastPolicies() {}

    public static String legacyCovenantForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a legacy covenant forecast code in its canonical LCF- form. */
    public static String normalizeLegacyCovenantForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCF-")) {
            return clean;
        }
        return String.format("LCF-%s", clean.replace(" ", "-"));
    }
}
