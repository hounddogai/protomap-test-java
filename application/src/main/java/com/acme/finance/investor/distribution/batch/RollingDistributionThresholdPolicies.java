package com.acme.finance.investor.distribution.batch;

import java.util.Locale;

public final class RollingDistributionThresholdPolicies {
    private RollingDistributionThresholdPolicies() {}

    public static int rollingDistributionThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a rolling distribution threshold code in its canonical RDT- form. */
    public static String normalizeRollingDistributionThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RDT-")) {
            return clean;
        }
        return String.format("RDT-%s", clean.replace(" ", "-"));
    }
}
