package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.Locale;

public final class PurchaseCardForecastPolicies {
    private PurchaseCardForecastPolicies() {}

    public static int purchaseCardForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a purchase card forecast code in its canonical PCF- form. */
    public static String normalizePurchaseCardForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCF-")) {
            return clean;
        }
        return String.format("PCF-%s", clean.replace(" ", "-"));
    }
}
