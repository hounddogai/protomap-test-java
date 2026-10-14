package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalPoolTierPolicies {
    private RegionalPoolTierPolicies() {}

    public static String regionalPoolTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a regional pool tier code in its canonical RPT- form. */
    public static String normalizeRegionalPoolTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPT-")) {
            return clean;
        }
        return String.format("RPT-%s", clean.replace(" ", "-"));
    }
}
