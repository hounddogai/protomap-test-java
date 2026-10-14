package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingMetricPolicies {
    private FilingMetricPolicies() {}

    /** Puts a filing metric code in its canonical FM- form. */
    public static String normalizeFilingMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FM-")) {
            return clean;
        }
        return String.format("FM-%s", clean.replace(" ", "-"));
    }

    public static double filingMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
