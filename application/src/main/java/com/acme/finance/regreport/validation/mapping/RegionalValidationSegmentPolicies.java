package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalValidationSegmentPolicies {
    private RegionalValidationSegmentPolicies() {}

    public static double regionalValidationSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a regional validation segment code in its canonical RVS- form. */
    public static String normalizeRegionalValidationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVS-")) {
            return clean;
        }
        return String.format("RVS-%s", clean.replace(" ", "-"));
    }
}
