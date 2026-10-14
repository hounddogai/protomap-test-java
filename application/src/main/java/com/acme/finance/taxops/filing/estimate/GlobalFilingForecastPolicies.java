package com.acme.finance.taxops.filing.estimate;

import java.util.Locale;

public final class GlobalFilingForecastPolicies {
    private GlobalFilingForecastPolicies() {}

    /** Puts a global filing forecast code in its canonical GFF- form. */
    public static String normalizeGlobalFilingForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GFF-")) {
            return clean;
        }
        return String.format("GFF-%s", clean.replace(" ", "-"));
    }

    public static int globalFilingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
