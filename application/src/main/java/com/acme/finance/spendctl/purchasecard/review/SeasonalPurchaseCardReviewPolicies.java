package com.acme.finance.spendctl.purchasecard.review;

import java.util.Locale;

public final class SeasonalPurchaseCardReviewPolicies {
    private SeasonalPurchaseCardReviewPolicies() {}

    /** Puts a seasonal purchase card review code in its canonical SPCR- form. */
    public static String normalizeSeasonalPurchaseCardReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCR-")) {
            return clean;
        }
        return String.format("SPCR-%s", clean.replace(" ", "-"));
    }

    public static int seasonalPurchaseCardReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
