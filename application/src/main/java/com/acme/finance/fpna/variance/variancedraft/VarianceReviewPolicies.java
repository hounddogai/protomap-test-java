package com.acme.finance.fpna.variance.variancedraft;

import java.util.Locale;

public final class VarianceReviewPolicies {
    private VarianceReviewPolicies() {}

    /** Puts a variance review code in its canonical VR- form. */
    public static String normalizeVarianceReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VR-")) {
            return clean;
        }
        return String.format("VR-%s", clean.replace(" ", "-"));
    }

    public static int varianceReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
