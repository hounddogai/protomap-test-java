package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictFilingForecastPolicies {
    private StrictFilingForecastPolicies() {}

    public static int strictFilingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String strictFilingForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a strict filing forecast code in its canonical SFF- form. */
    public static String normalizeStrictFilingForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFF-")) {
            return clean;
        }
        return String.format("SFF-%s", clean.replace(" ", "-"));
    }
}
