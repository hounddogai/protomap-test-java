package com.acme.finance.investor.distribution.variance;

import java.util.Locale;

public final class DistributionReviewPolicies {
    private DistributionReviewPolicies() {}

    public static int distributionReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a distribution review code in its canonical DR- form. */
    public static String normalizeDistributionReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DR-")) {
            return clean;
        }
        return String.format("DR-%s", clean.replace(" ", "-"));
    }
}
